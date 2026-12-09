/*
 * Copyright (c) 1995, 2014, Oracle and/or its affiliates. All rights reserved.
 * ORACLE PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 */

package java.util;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.LongBuffer;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

/**
 * This class implements a vector of bits that grows as needed. Each
 * component of the bit set has a {@code boolean} value. The
 * bits of a {@code BitSet} are indexed by nonnegative integers.
 * Individual indexed bits can be examined, set, or cleared. One
 * {@code BitSet} may be used to modify the contents of another
 * {@code BitSet} through logical AND, logical inclusive OR, and
 * logical exclusive OR operations.
 *
 * <p>By default, all bits in the set initially have the value
 * {@code false}.
 *
 * <p>Every bit set has a current size, which is the number of bits
 * of space currently in use by the bit set. Note that the size is
 * related to the implementation of a bit set, so it may change with
 * implementation. The length of a bit set relates to logical length
 * of a bit set and is defined independently of implementation.
 *
 * <p>Unless otherwise noted, passing a null parameter to any of the
 * methods in a {@code BitSet} will result in a
 * {@code NullPointerException}.
 *
 * <p>A {@code BitSet} is not safe for multithreaded use without
 * external synchronization.
 *
 * <p>
 * 该类实现了一个按需增长的位向量。位集合的每个组件都有一个布尔值。BitSet 的各个位由非负整数索引。可以检查、设置或清除单个索引位。
 * 一个 BitSet 可以通过逻辑与、逻辑或以及逻辑异或操作来修改另一个 BitSet 的内容。
 * </p>
 * <p>
 * 默认情况下，集合中的所有位最初都具有 false 值。
 * </p>
 * <p>
 * 每个位集合都有一个当前大小，即当前位集合中正在使用的位数。请注意，大小与位集合的实现有关，因此可能随实现而变化。位集合的长度与位集合的逻辑长度相关，并且定义与实现无关。
 * </p>
 * <p>
 * 除非另有说明，将 null 参数传递给 BitSet 中的任何方法都将导致 NullPointerException。
 * </p>
 * <p>
 * 如果没有外部同步，BitSet 在多线程使用中是不安全的
 * </p>
 *
 * <p>
 * 这里大致说一下BitSet的作用:
 *   BitSet作用就是位图, 能够大大降低内存的使用. BitSet就是一个二进制(bit)位的数组, 数组中每一个元素只能存0或者1(这就是二进制位)。
 *   举个例子, 如果要对10亿个手机号进行去重, 我们会怎么做呢?
 *   注: 因为手机号第一位都是1, 所以可以不用保存, 只保存后10位就可以
 *   a) 使用long[]数组存每一个手机号?
 *      两个缺陷:
 *      1) 每一个long占用8字节, 10亿个手机号占用的内存是 8byte * 10_0000_0000 = 8byte * 10_0000_0000 / 1024 / 1024 ≈ 7,629M, 也就是需要7.6G的内存, 这能忍受?
 *      2) long[]数组存下了所有手机号后, 如果要判断一个号码存不存在怎么处理? 遍历long[]数组中10亿个元素,一一进行比对? 这能忍受?
 *   b) 使用String[]数组存每一个手机号?
 *      两个缺陷:
 *      1) 每一个String占用的内存更大,需要10个字节才能存一个手机号(第一位的1不用存), 10亿个手机号占用的内存是 10byte * 10_0000_0000 = 10byte * 10_0000_0000 / 1024 / 1024 ≈ 9536M, 也就是需要9.5G的内存, 这能忍受?
 *      2) String[]数组存下了所有手机号后, 如果要判断一个号码存不存在怎么处理? 遍历String[]数组中10亿个元素,一一进行比对? 这能忍受?
 *   c) 使用BitSet?
 *      因为手机号第一位的1不用存, 所以只需要存的是10位数字, 最大就是9999999999, 所以我们BitSet中设置100亿个bit位, 当我们存入一个手机号的时候,
 *      假如是 18311112222 这个手机号, 我们就在BitSet中索引下标为 8311112222 这个位置设置为1, 此时可以看出来我们是用索引下标来表示元素, 索引下标位置的内存为0或者1表示是/否的两种可能
 *      我们看一下两个问题是如何解决的:
 *      1) 内存占用问题: 100亿个bit = 100_0000_0000 / 8 / 1024 / 1024 ≈ 1192M, 也就是只需要1.2G的内存, 相比于前面两种方式节省了大量的内存
 *      2) 查找的问题: 现在有一个手机号要进行查找, 我们直接拿着这个手机号作为索引到bit数组中进行查找, 只需要1次查找, 不需要进行10依次, 效率飞跃
 * </p>
 * @author  Arthur van Hoff
 * @author  Michael McCloskey
 * @author  Martin Buchholz
 * @since   JDK1.0
 */
public class BitSet implements Cloneable, java.io.Serializable {
    /*
     * BitSets are packed into arrays of "words."  Currently a word is
     * a long, which consists of 64 bits, requiring 6 address bits.
     * The choice of word size is determined purely by performance concerns.
     *
     * BitSet内部用long[] word存位,每个long有64位, ADDRESS_BITS_PER_WORD字段定义一个bit在words数组中属于哪一个long,需要右移多少位,因为2^6=64(正好是一个long的二进制位数)
     * 举一个例子, set(232)是对BitSet中下标为232位置的元素设置为1,那么232这个下标属于第几个long呢？
     * 我们当然可以使用 232/64 这样来做除法,但是除法运算的效率要低一些,所以Java选择使用位移来做运算 232 >> 6(ADDRESS_BITS_PER_WORD), 即将232右移6位, 也就相当于 232/64 了
     */
    private final static int ADDRESS_BITS_PER_WORD = 6;
    // 一个word占多少bit位,这里就是64个二进制位
    private final static int BITS_PER_WORD = 1 << ADDRESS_BITS_PER_WORD;
    // 掩码, 值为63, 使用掩码做与运算(&)会很高效
    // 比如索引232, 232 >> 6 得到3, 232 & 63 得到 40, 所以它位于words[3]的第40位。
    private final static int BIT_INDEX_MASK = BITS_PER_WORD - 1;

    /* Used to shift left or right for a partial word mask */
    // long的全1掩码,用于按位运算
    private static final long WORD_MASK = 0xffffffffffffffffL;

    /**
     * @serialField bits long[]
     *
     * The bits in this BitSet.  The ith bit is stored in bits[i/64] at
     * bit position i % 64 (where bit position 0 refers to the least
     * significant bit and 63 refers to the most significant bit).
     *
     * <p>
     * 该 BitSet 中的各个位。第 i 位存储在 bits[i/64] 的第 i % 64 个位位置上（其中位位置 0 指最低有效位，63 指最高有效位）
     * </p>
     */
    private static final ObjectStreamField[] serialPersistentFields = {
        new ObjectStreamField("bits", long[].class),
    };

    /**
     * The internal field corresponding to the serialField "bits".
     *
     * <p>
     * 与 serialField “bits” 对应的内部字段
     * 真正存储bit的数组, 因为Java中没有bit这个数据类型, 所以Java使用long[]数组, 唯一的区别就是一个long表示64bit
     * 当然也可以使用byte[]、int[]数组等, 只不过Java选择了long[]数组
     * </p>
     *
     * 我们要区分清楚几个易混淆的概念:
     * 现在假设BitSet中索引为1、3、100的位置被设置为true,就相当于执行了set(1)、set(3)、set(100)这三个方法
     *      方法	        含义	                                结果
     *      length()	    最高设置位索引 + 1（逻辑大小）	            101
     *      size()	        内部实际分配的位数（容量，64 的倍数）	    128
     *      cardinality()	值为 true 的位的个数	                    3
     * 这里解释一下:
     *      虽然我们只对索引为1、3、100的位置进行了设置,但是为了容纳下标100,BitSet会分配两个word,也就是两个long,每个long有64位
     *      - size()返回的是开辟的数组的容量, 以bit计数, 所以是128
     *      - length()返回最高设置位索引+1=100+1=101(注: 最高设置位指的就是索引为100的这个位置, 因为它是我们设置的最大索引)
     *      - cardinality()返回的是值为true的位的个数,也就是我们设置的三个位置, 所以是3
     */
    private long[] words;

    /**
     * The number of words in the logical size of this BitSet.
     *
     * 已使用的words数组中的"逻辑字数"（不一定等于words.length）
     * 打个比方, 我们新建了一个BitSet, words是100个元素的数组, 那么words.length就是100, 但是我们只使用了前10个元素, 那么wordsInUse就是10
     *
     * 假如有如下数组:
     *  [10, 31313, 0, 0, 390, 0, 0, 0, 0, 0]
     *  根据recalculateWordsInUse()方法, 从后往前找到第一个非0的元素, 那么wordsInUse就是5, 因为第5个元素390是最后一个非0的元素, 所以wordsInUse就是5
     */
    private transient int wordsInUse = 0;

    /**
     * Whether the size of "words" is user-specified.  If so, we assume
     * the user knows what he's doing and try harder to preserve it.
     *
     * ‌“words”的大小是否由用户指定。如果是，我们假定用户清楚自己在做什么，并更努力地保留它
     *
     * 标记words数组的大小是否由用户指定（影响自动扩容策略）
     * false: 不是用户指定的
     * true: 是用户指定的
     */
    private transient boolean sizeIsSticky = false;

    /* use serialVersionUID from JDK 1.0.2 for interoperability */
    private static final long serialVersionUID = 7997698588986878753L;

    /**
     * Given a bit index, return word index containing it.
     * 计算bitIndex所在的word数组下标, 给定一个位索引，返回这个位索引在数组中哪一个long中, 计算方法就是 bitIndex / 64
     */
    private static int wordIndex(int bitIndex) {
        return bitIndex >> ADDRESS_BITS_PER_WORD;
    }

    /**
     * Every public method must preserve these invariants.
     * 每个公共方法都必须保持这些不变量
     */
    private void checkInvariants() {
        // 要么没有在用的word(wordsInUse); 如果有在用的word，最后一个在用的word不能为0（否则应该缩减wordsInUse）
        assert(wordsInUse == 0 || words[wordsInUse - 1] != 0);
        // wordsInUse必须在合法范围[0, words.length]内
        assert(wordsInUse >= 0 && wordsInUse <= words.length);
        // 如果words全部被使用了,那么wordInUse=words.length; 如果word没有全部被使用, wordsInUse之后的第一个word必须为0（保证未使用区域干净）
        assert(wordsInUse == words.length || words[wordsInUse] == 0);
    }

    /**
     * Sets the field wordsInUse to the logical size in words of the bit set.
     * WARNING:This method assumes that the number of words actually in use is
     * less than or equal to the current value of wordsInUse!
     *
     * <p>
     * 将 wordsInUse 字段设置为该位集（bit set）以字（word）为单位的逻辑大小
     * 警告: 此方法假设实际使用的字数量小于或等于 wordsInUse 的当前值！
     *
     * 用途： 当执行clear、andNot等操作后，高位或许变成全0，需收缩逻辑大小。
     * </p>
     */
    private void recalculateWordsInUse() {
        // Traverse the bitset until a used word is found
        // 从后往前遍历位集，直到找到一个已使用的字（word）
        // 假如有一个数组: [10, 31313, 0, 0, 390, 0, 0, 0, 0, 0], 那么wordsInUse就是5, 因为第5个元素390是最后一个非0的元素, 所以wordsInUse就是5
        int i;
        for (i = wordsInUse-1; i >= 0; i--)
            if (words[i] != 0)
                break;

        wordsInUse = i+1; // The new logical size 新的逻辑大小
    }

    /**
     * Creates a new bit set. All bits are initially {@code false}.
     *
     * 创建一个新的bit set, 所有的bits都设置为false(0)
     */
    public BitSet() {
        initWords(BITS_PER_WORD);
        sizeIsSticky = false;
    }

    /**
     * Creates a bit set whose initial size is large enough to explicitly
     * represent bits with indices in the range {@code 0} through
     * {@code nbits-1}. All bits are initially {@code false}.
     *
     * @param  nbits the initial size of the bit set
     * @throws NegativeArraySizeException if the specified initial size
     *         is negative
     */
    public BitSet(int nbits) {
        // nbits can't be negative; size 0 is OK
        if (nbits < 0)
            throw new NegativeArraySizeException("nbits < 0: " + nbits);

        initWords(nbits);
        sizeIsSticky = true;
    }

    /**
     * 初始化words数组, 计算words数组的长度, 并创建words数组
     * @param nbits 需要表示的bit位数
     */
    private void initWords(int nbits) {
        // 这里之所以要先nbits-1,是为了保证nbits是能被64整除时,也能计算正确, 这里的写法更巧妙一点
        /**
         * 如果我们正常写,可能是如下的写法:
         *  int length = nbits % 64 == 0 ? nbits / 64 : nbits / 64 + 1
         *  words = new long[length];
         *
         * 下面的写法更巧妙一些, 让我们用几个数字验证一下:
         *  a) 当 nbits 是 64时, wordIndex(64-1) + 1 = wordIndex(63) + 1 = 0 + 1 = 1, 正确
         *  b) 当 nbits 是 65时, wordIndex(65-1) + 1 = wordIndex(64) + 1 = 1 + 1 = 2, 正确
         */
        words = new long[wordIndex(nbits-1) + 1];
    }

    /**
     * Creates a bit set using words as the internal representation.
     * The last word (if there is one) must be non-zero.
     *
     * 使用字（word）作为内部表示来创建位集。
     * 最后一个字（如果存在）必须非零。
     */
    private BitSet(long[] words) {
        this.words = words;
        this.wordsInUse = words.length;
        checkInvariants();
    }

    /**
     * Returns a new bit set containing all the bits in the given long array.
     *
     * <p>More precisely,
     * <br>{@code BitSet.valueOf(longs).get(n) == ((longs[n/64] & (1L<<(n%64))) != 0)}
     * <br>for all {@code n < 64 * longs.length}.
     *
     * <p>This method is equivalent to
     * {@code BitSet.valueOf(LongBuffer.wrap(longs))}.
     *
     * <p>
     * 返回一个新的位集，其中包含给定 long 数组中的所有位
     * </p>
     * <p>
     * BitSet.valueOf(longs).get(n) == ((longs[n/64] & (1L<<(n%64))) != 0)
     * 左侧: BitSet.valueOf(longs).get(n) 表示从 long[] 创建 BitSet 后, 获取第n位的值(true或者false)
     * 右侧: (longs[n/64] & (1L<<(n%64))) != 0
     *      分为三步理解:
     *      1. 定位数组元素: longs[n/64] 表示获取longs数组中第n/64个元素, 因为每个long有64位, 所以第n位所在的long就是n/64
     *      2. 构造掩码: (1L<<(n%64)) 表示将1左移n%64位, 也就是获取第n位在longs[n/64]中的位置, 因为一个long有64bit, 这是确定在long[]数组的哪一个bit
     *      3. 按位与判断: longs[n/64] & (1L<<(n%64)) 表示获取longs[n/64]中第n位的值, 如果为0表示false, 不为0表示true
     *        举例: 假设 longs = {0b1010L}（十进制 10），验证 n = 3：
     *        longs[0] = 0b...00001010  (注意是有64位二进制的,高位省略了)
     *        ↑ bit3 = 1
     *
     *        ① n / 64 = 3 / 64 = 0       → longs[0]
     *        ② n % 64 = 3 % 64 = 3       → 1L << 3 = 0b...00001000
     *        ③ longs[0] & mask:
     *
     *        0b...00001010   (longs[0] = 10)
     *      & 0b...00001000   (mask)
     *        ───────────────
     *        0b...00001000   ≠ 0  → true ✅
     *
     *        所以 BitSet.valueOf(longs).get(3) == true
     * </p>
     *
     * @param longs a long array containing a little-endian representation
     *        of a sequence of bits to be used as the initial bits of the
     *        new bit set
     * @return a {@code BitSet} containing all the bits in the long array
     * @since 1.7
     */
    public static BitSet valueOf(long[] longs) {
        // 从数组末尾向前扫描，跳过值为 0 的元素，确定有效长度 n
        int n;
        for (n = longs.length; n > 0 && longs[n - 1] == 0; n--)
            ;
        // Arrays.copyOf(longs, n) 会创建一个新的数组，长度为 n，并将 longs 数组的前 n 个元素复制到新数组中
        return new BitSet(Arrays.copyOf(longs, n));
    }

    /**
     * Returns a new bit set containing all the bits in the given long
     * buffer between its position and limit.
     *
     * <p>More precisely,
     * <br>{@code BitSet.valueOf(lb).get(n) == ((lb.get(lb.position()+n/64) & (1L<<(n%64))) != 0)}
     * <br>for all {@code n < 64 * lb.remaining()}.
     *
     * <p>The long buffer is not modified by this method, and no
     * reference to the buffer is retained by the bit set.
     *
     * @param lb a long buffer containing a little-endian representation
     *        of a sequence of bits between its position and limit, to be
     *        used as the initial bits of the new bit set
     * @return a {@code BitSet} containing all the bits in the buffer in the
     *         specified range
     * @since 1.7
     */
    public static BitSet valueOf(LongBuffer lb) {
        lb = lb.slice();
        int n;
        for (n = lb.remaining(); n > 0 && lb.get(n - 1) == 0; n--)
            ;
        long[] words = new long[n];
        lb.get(words);
        return new BitSet(words);
    }

    /**
     * Returns a new bit set containing all the bits in the given byte array.
     *
     * <p>More precisely,
     * <br>{@code BitSet.valueOf(bytes).get(n) == ((bytes[n/8] & (1<<(n%8))) != 0)}
     * <br>for all {@code n <  8 * bytes.length}.
     *
     * <p>This method is equivalent to
     * {@code BitSet.valueOf(ByteBuffer.wrap(bytes))}.
     *
     * @param bytes a byte array containing a little-endian
     *        representation of a sequence of bits to be used as the
     *        initial bits of the new bit set
     * @return a {@code BitSet} containing all the bits in the byte array
     * @since 1.7
     */
    public static BitSet valueOf(byte[] bytes) {
        return BitSet.valueOf(ByteBuffer.wrap(bytes));
    }

    /**
     * Returns a new bit set containing all the bits in the given byte
     * buffer between its position and limit.
     *
     * <p>More precisely,
     * <br>{@code BitSet.valueOf(bb).get(n) == ((bb.get(bb.position()+n/8) & (1<<(n%8))) != 0)}
     * <br>for all {@code n < 8 * bb.remaining()}.
     *
     * <p>The byte buffer is not modified by this method, and no
     * reference to the buffer is retained by the bit set.
     *
     * @param bb a byte buffer containing a little-endian representation
     *        of a sequence of bits between its position and limit, to be
     *        used as the initial bits of the new bit set
     * @return a {@code BitSet} containing all the bits in the buffer in the
     *         specified range
     * @since 1.7
     */
    public static BitSet valueOf(ByteBuffer bb) {
        bb = bb.slice().order(ByteOrder.LITTLE_ENDIAN);
        int n;
        for (n = bb.remaining(); n > 0 && bb.get(n - 1) == 0; n--)
            ;
        long[] words = new long[(n + 7) / 8];
        bb.limit(n);
        int i = 0;
        while (bb.remaining() >= 8)
            words[i++] = bb.getLong();
        for (int remaining = bb.remaining(), j = 0; j < remaining; j++)
            words[i] |= (bb.get() & 0xffL) << (8 * j);
        return new BitSet(words);
    }

    /**
     * Returns a new byte array containing all the bits in this bit set.
     *
     * <p>More precisely, if
     * <br>{@code byte[] bytes = s.toByteArray();}
     * <br>then {@code bytes.length == (s.length()+7)/8} and
     * <br>{@code s.get(n) == ((bytes[n/8] & (1<<(n%8))) != 0)}
     * <br>for all {@code n < 8 * bytes.length}.
     *
     * @return a byte array containing a little-endian representation
     *         of all the bits in this bit set
     * @since 1.7
    */
    public byte[] toByteArray() {
        int n = wordsInUse;
        if (n == 0)
            return new byte[0];
        // 前n-1个long,每个占满8字节
        int len = 8 * (n-1);
        // 最后一个 long 可能不需要 8 字节，逐字节右移计算实际需要几个字节
        for (long x = words[n - 1]; x != 0; x >>>= 8)
            len++;
        byte[] bytes = new byte[len];
        ByteBuffer bb = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
        // 先把前n-1个long写入byte数组
        for (int i = 0; i < n - 1; i++) {
            bb.putLong(words[i]);
        }
        // 最后一个 long 可能不需要 8 字节，逐字节写入byte数组(注意:是从低位开始写的)
        for (long x = words[n - 1]; x != 0; x >>>= 8) {
            // x & 0xff 获取 x 的最低 8 位, 然后强制转换为 byte 类型, 放入字节数组中
            bb.put((byte) (x & 0xff));
        }
        return bytes;
    }

    /**
     * Returns a new long array containing all the bits in this bit set.
     *
     * <p>More precisely, if
     * <br>{@code long[] longs = s.toLongArray();}
     * <br>then {@code longs.length == (s.length()+63)/64} and
     * <br>{@code s.get(n) == ((longs[n/64] & (1L<<(n%64))) != 0)}
     * <br>for all {@code n < 64 * longs.length}.
     *
     * @return a long array containing a little-endian representation
     *         of all the bits in this bit set
     * @since 1.7
    */
    public long[] toLongArray() {
        return Arrays.copyOf(words, wordsInUse);
    }

    /**
     * Ensures that the BitSet can hold enough words.
     *
     * 确保 BitSet 可以容纳足够的 long 数组元素
     *
     * @param wordsRequired the minimum acceptable number of words.
     */
    private void ensureCapacity(int wordsRequired) {
        if (words.length < wordsRequired) {
            // Allocate larger of doubled size or required size
            int request = Math.max(2 * words.length, wordsRequired);
            words = Arrays.copyOf(words, request);
            sizeIsSticky = false;
        }
    }

    /**
     * Ensures that the BitSet can accommodate a given wordIndex,
     * temporarily violating the invariants.  The caller must
     * restore the invariants before returning to the user,
     * possibly using recalculateWordsInUse().
     *
     * 确保 BitSet 能够容纳指定的 wordIndex，期间可能会暂时违反不变量。调用者必须在返回给用户之前恢复这些不变量，可能需要使用 recalculateWordsInUse() 方法。
     *
     * @param wordIndex the index to be accommodated.
     */
    private void expandTo(int wordIndex) {
        // wordIndex是从0开始的索引，所以需要加1来表示需要的长度
        int wordsRequired = wordIndex+1;
        if (wordsInUse < wordsRequired) {
            ensureCapacity(wordsRequired);
            wordsInUse = wordsRequired;
        }
    }

    /**
     * Checks that fromIndex ... toIndex is a valid range of bit indices.
     */
    private static void checkRange(int fromIndex, int toIndex) {
        if (fromIndex < 0)
            throw new IndexOutOfBoundsException("fromIndex < 0: " + fromIndex);
        if (toIndex < 0)
            throw new IndexOutOfBoundsException("toIndex < 0: " + toIndex);
        if (fromIndex > toIndex)
            throw new IndexOutOfBoundsException("fromIndex: " + fromIndex + " > toIndex: " + toIndex);
    }

    /**
     * Sets the bit at the specified index to the complement of its current value.
     *
     * 将指定索引处的位设置为其当前值的补值（即取反）
     *
     * 注意: 在逻辑上bitIndex就像是数组元素的索引一样, 是从左往右的;
     *       但是在底层words数组的存储上bitIndex却是从右往左的;
     *       这没有什么问题, 我们关注是逻辑上的bitIndex位置,只要我们对这个位置的操作(set/flip/clear等)是正确的,其底层也是对应的,那就没有问题
     *
     * @param  bitIndex the index of the bit to flip
     * @throws IndexOutOfBoundsException if the specified index is negative
     * @since  1.4
     */
    public void flip(int bitIndex) {
        if (bitIndex < 0)
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);

        int wordIndex = wordIndex(bitIndex);
        expandTo(wordIndex);

        /**
         * 将 long 类型的 1 左移 bitIndex 位，生成一个只有目标位为 1的掩码
         * 关键细节: Java 中 long 的移位运算会对右操作数自动取模 64，即:
         *      1L << bitIndex 相当于 1L << (bitIndex % 64)
         * 所以即使 bitIndex = 65，实际执行的是 1L << 1，不需要手动取余。
         * 例子:
         *      bitIndex = 3:   1L << 3  = 0b...00001000
         *      bitIndex = 65:  1L << 65 = 1L << (65%64) = 1L << 1 = 0b...00000010
         *
         * 异或赋值（翻转）:
         *      ^ 是按位异或（XOR） 运算符，其核心特性:
         *        原位值	掩码位	XOR 结果	效果
         *        0	    1	    1	        0 → 1 ✅ 翻转
         *        1	    1	    0	        1 → 0 ✅ 翻转
         *        0	    0	    0	        不变
         *        1	    0	    1	        不变
         *        总结: 与 1 异或 = 翻转，与 0 异或 = 保持不变
         *      因此，words[wordIndex] ^= (1L << bitIndex) 的作用是将指定索引处的位翻转。
         */
        words[wordIndex] ^= (1L << bitIndex);

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Sets each bit from the specified {@code fromIndex} (inclusive) to the
     * specified {@code toIndex} (exclusive) to the complement of its current
     * value.
     *
     * 将指定 fromIndex（包含）到指定 toIndex（不包含）范围内的每个位设置为其当前值的补值（即取反）
     *
     * 注意: 站在逻辑视角上, fromIndex 和 toIndex 是从左往右的,
     *       具体底层words数组是从右往左数的, 还是从左往右数的, 我们不关心, 只需要BitSet类中各种方法中对words数组位置的判定一致, 我们得到的结果就是正确的
     *
     * @param  fromIndex index of the first bit to flip
     * @param  toIndex index after the last bit to flip
     * @throws IndexOutOfBoundsException if {@code fromIndex} is negative,
     *         or {@code toIndex} is negative, or {@code fromIndex} is
     *         larger than {@code toIndex}
     * @since  1.4
     */
    public void flip(int fromIndex, int toIndex) {
        checkRange(fromIndex, toIndex);

        if (fromIndex == toIndex)
            return;

        int startWordIndex = wordIndex(fromIndex);
        // toIndex之所以要减1, 是因为toIndex是开区间(即不包含toIndex)
        int endWordIndex   = wordIndex(toIndex - 1);
        expandTo(endWordIndex);

        /**
         * 这里要注意一下:
         * 方法接收的参数: fromIndex, toIndex 是从左到右计数的
         * 但是下面的注释中fromIndex、toIndex是指在二进制序列中的位置, 一般是从右到左的计数的
         */

        /**
         * 将 WORD_MASK 左移 fromIndex 位
         * 目的：生成一个掩码，使得从 fromIndex 开始往高位的所有位都是 1，而低位是 0
         *      即 111....11(fromIndex)0000... 这样
         *      比如 fromIndex 是3, 那么 firstWordMask = WORD_MASK << 3 = 111...111000;
         */
        long firstWordMask = WORD_MASK << fromIndex;
        /**
         * 将 WORD_MASK 右移 -toIndex 位（无符号右移 >>>）
         * 注意: 这里利用了 Java 移位取模的特性。-toIndex 对 64 取模相当于 64 - (toIndex % 64)
         * 目的: 生成一个掩码，使得 toIndex 之前的位（在最后一个字内）是 1，而 toIndex 及其之后的位是 0
         *       注意: 这里说说的 toIndex之前的位指的是 一个二进制序列中 toIndex 右边的, toIndex之后的指的是toIndex左边的
         *       最终生成的结果类似: 000...0(toIndex)111111
         *       比如 toIndex 是60, 那么 lastWordMask = WORD_MASK >>> -60 = WORD_MASK >>> (64-60) = WORD_MASK >>> 4 = 0000111...111;
         */
        long lastWordMask  = WORD_MASK >>> -toIndex;
        if (startWordIndex == endWordIndex) {
            // Case 1: One word
            // fromIndex 和 toIndex 落在同一个 long 元素中
            // 以 fromIndex=3,toIndex=60为例, firstWordMask = 111...111000, lastWordMask = 0000111...111;
            // firstWordMask & lastWordMask = 111...111000 & 0000111...111 = 0000111...111000;
            // words[startWordIndex] ^= (firstWordMask & lastWordMask) 就是words[startWordIndex]这个long元素从fromIndex(从右往左第3位)到toIndex(从右往左第60位)全部翻转
            words[startWordIndex] ^= (firstWordMask & lastWordMask);
        } else {
            // Case 2: Multiple words
            // fromIndex 和 toIndex 不在一个word
            // Handle first word
            words[startWordIndex] ^= firstWordMask;

            // Handle intermediate words, if any
            // 将 startIndex+1 到 endWordIndex-1 之前的 word 全部翻转
            for (int i = startWordIndex+1; i < endWordIndex; i++)
                words[i] ^= WORD_MASK;

            // Handle last word
            // 处理最后一个word
            words[endWordIndex] ^= lastWordMask;
        }

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Sets the bit at the specified index to {@code true}.
     *
     * 将指定索引处的位设置为true, 也就是指定位置设置为1
     *
     * @param  bitIndex a bit index
     * @throws IndexOutOfBoundsException if the specified index is negative
     * @since  JDK1.0
     */
    public void set(int bitIndex) {
        if (bitIndex < 0)
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);

        int wordIndex = wordIndex(bitIndex);
        expandTo(wordIndex);

        /**
         * 这里注意:
         *   如果bitIndex非常大, 比如bitIndex=65, 那么1L << bitIndex = 1L << 65 = 1L << (65%64) = 1L << 1 = 0b10
         *   也就是说, 1L << bitIndex 这个操作是对bitIndex取模64的, 也就是只会影响到words[wordIndex]这个long元素
         *   因此, 即使bitIndex非常大, 也不会影响到其他的long元素, 只会影响到words[wordIndex]这个long元素
         */
        words[wordIndex] |= (1L << bitIndex); // Restores invariants

        checkInvariants();
    }

    /**
     * Sets the bit at the specified index to the specified value.
     *
     * 将指定索引处的位设置为指定值
     *
     * @param  bitIndex a bit index
     * @param  value a boolean value to set
     * @throws IndexOutOfBoundsException if the specified index is negative
     * @since  1.4
     */
    public void set(int bitIndex, boolean value) {
        if (value)
            set(bitIndex);
        else
            clear(bitIndex);
    }

    /**
     * Sets the bits from the specified {@code fromIndex} (inclusive) to the
     * specified {@code toIndex} (exclusive) to {@code true}.
     *
     * 将指定 fromIndex（包含）到指定 toIndex（不包含）范围内的位设置为 true
     *
     * @param  fromIndex index of the first bit to be set
     * @param  toIndex index after the last bit to be set
     * @throws IndexOutOfBoundsException if {@code fromIndex} is negative,
     *         or {@code toIndex} is negative, or {@code fromIndex} is
     *         larger than {@code toIndex}
     * @since  1.4
     */
    public void set(int fromIndex, int toIndex) {
        checkRange(fromIndex, toIndex);

        if (fromIndex == toIndex)
            return;

        // Increase capacity if necessary
        int startWordIndex = wordIndex(fromIndex);
        int endWordIndex   = wordIndex(toIndex - 1);
        expandTo(endWordIndex);

        /**
         * 这里的代码解释可以参考 flip(int fromIndex, int toIndex) 方法中代码的每一行注释
         */
        long firstWordMask = WORD_MASK << fromIndex;
        long lastWordMask  = WORD_MASK >>> -toIndex;
        if (startWordIndex == endWordIndex) {
            // Case 1: One word
            words[startWordIndex] |= (firstWordMask & lastWordMask);
        } else {
            // Case 2: Multiple words
            // Handle first word
            words[startWordIndex] |= firstWordMask;

            // Handle intermediate words, if any
            for (int i = startWordIndex+1; i < endWordIndex; i++)
                words[i] = WORD_MASK;

            // Handle last word (restores invariants)
            words[endWordIndex] |= lastWordMask;
        }

        checkInvariants();
    }

    /**
     * Sets the bits from the specified {@code fromIndex} (inclusive) to the
     * specified {@code toIndex} (exclusive) to the specified value.
     *
     * @param  fromIndex index of the first bit to be set
     * @param  toIndex index after the last bit to be set
     * @param  value value to set the selected bits to
     * @throws IndexOutOfBoundsException if {@code fromIndex} is negative,
     *         or {@code toIndex} is negative, or {@code fromIndex} is
     *         larger than {@code toIndex}
     * @since  1.4
     */
    public void set(int fromIndex, int toIndex, boolean value) {
        if (value)
            set(fromIndex, toIndex);
        else
            clear(fromIndex, toIndex);
    }

    /**
     * Sets the bit specified by the index to {@code false}.
     *
     * 将索引指定的位设置为false, 也就是设置为0
     *
     * @param  bitIndex the index of the bit to be cleared
     * @throws IndexOutOfBoundsException if the specified index is negative
     * @since  JDK1.0
     */
    public void clear(int bitIndex) {
        if (bitIndex < 0)
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);

        int wordIndex = wordIndex(bitIndex);
        if (wordIndex >= wordsInUse)
            return;

        /**
         * 第一步: 1L << bitIndex 执行之后只有bitIndex位置(从右往左)的值是1,其他位置都是0
         * 第二步: ~(1L << bitIndex) 取反操作, 执行之后只有bitIndex位置(从右往左)的值是0,其他都是1
         * 第三步: words[wordIndex] = words[wordIndex] & ~(1L << bitIndex), 与操作, 执行之后只有words[wordIndex]这个元素bitIndex位置(从右往左)是0,其他位置的值由words[wordIndex]这个元素决定, 这就是实现了清除/重置bitIndex位置的值
         */
        words[wordIndex] &= ~(1L << bitIndex);

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Sets the bits from the specified {@code fromIndex} (inclusive) to the specified {@code toIndex} (exclusive) to {@code false}.
     *
     * 将从指定的 fromIndex（包含）到指定的 toIndex（不包含）的位设置为 false, 也就是设置为0。
     *
     * 注意: 站在逻辑视角上, fromIndex 和 toIndex 是从左往右的,
     *       具体底层words数组是从右往左数的, 还是从左往右数的, 我们不关心, 只需要BitSet类中各种方法中对words数组位置的判定一致, 我们得到的结果就是正确的
     *
     * 这个方法的代码可以参考 flip(int bitIndex)方法
     * @param  fromIndex index of the first bit to be cleared
     * @param  toIndex index after the last bit to be cleared
     * @throws IndexOutOfBoundsException if {@code fromIndex} is negative,
     *         or {@code toIndex} is negative, or {@code fromIndex} is
     *         larger than {@code toIndex}
     * @since  1.4
     */
    public void clear(int fromIndex, int toIndex) {
        checkRange(fromIndex, toIndex);

        if (fromIndex == toIndex)
            return;

        int startWordIndex = wordIndex(fromIndex);
        if (startWordIndex >= wordsInUse)
            return;

        // toIndex之所以要减1, 是因为toIndex是开区间(即不包含toIndex)
        int endWordIndex = wordIndex(toIndex - 1);
        if (endWordIndex >= wordsInUse) {
            toIndex = length();
            endWordIndex = wordsInUse - 1;
        }

        long firstWordMask = WORD_MASK << fromIndex;
        long lastWordMask  = WORD_MASK >>> -toIndex;
        if (startWordIndex == endWordIndex) {
            // Case 1: One word
            words[startWordIndex] &= ~(firstWordMask & lastWordMask);
        } else {
            // Case 2: Multiple words
            // Handle first word
            words[startWordIndex] &= ~firstWordMask;

            // Handle intermediate words, if any
            for (int i = startWordIndex+1; i < endWordIndex; i++)
                words[i] = 0;

            // Handle last word
            words[endWordIndex] &= ~lastWordMask;
        }

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Sets all of the bits in this BitSet to {@code false}.
     *
     * @since 1.4
     */
    public void clear() {
        while (wordsInUse > 0)
            words[--wordsInUse] = 0;
    }

    /**
     * Returns the value of the bit with the specified index. The value
     * is {@code true} if the bit with the index {@code bitIndex}
     * is currently set in this {@code BitSet}; otherwise, the result
     * is {@code false}.
     *
     * 返回指定索引处的位值。如果此 BitSet 中索引为 bitIndex 的位当前已设置，则值为 true；否则，结果为 false。
     *
     * @param  bitIndex   the bit index
     * @return the value of the bit with the specified index
     * @throws IndexOutOfBoundsException if the specified index is negative
     */
    public boolean get(int bitIndex) {
        if (bitIndex < 0)
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);

        checkInvariants();

        int wordIndex = wordIndex(bitIndex);
        return (wordIndex < wordsInUse)
            && ((words[wordIndex] & (1L << bitIndex)) != 0);
    }

    /**
     * Returns a new {@code BitSet} composed of bits from this {@code BitSet}
     * from {@code fromIndex} (inclusive) to {@code toIndex} (exclusive).
     *
     * 返回一个新的 BitSet，由当前 BitSet 中从 fromIndex（包含）到 toIndex（不包含）范围内的位组成
     *
     * @param  fromIndex index of the first bit to include
     * @param  toIndex index after the last bit to include 包含在范围内的最后一个位之后的索引
     * @return a new {@code BitSet} from a range of this {@code BitSet}
     * @throws IndexOutOfBoundsException if {@code fromIndex} is negative,
     *         or {@code toIndex} is negative, or {@code fromIndex} is
     *         larger than {@code toIndex}
     * @since  1.4
     */
    public BitSet get(int fromIndex, int toIndex) {
        checkRange(fromIndex, toIndex);

        checkInvariants();

        int len = length();

        // If no set bits in range return empty bitset
        if (len <= fromIndex || fromIndex == toIndex)
            return new BitSet(0);

        // An optimization
        // 把 toIndex 收缩到 len，因为 len 之后全是 0，拷贝它们毫无意义。
        if (toIndex > len)
            toIndex = len;

        BitSet result = new BitSet(toIndex - fromIndex);
        // 目标words数量, 用 -1 再 +1 是标准的向上取整技巧，避免 64 的整数倍多算一个 word
        int targetWords = wordIndex(toIndex - fromIndex - 1) + 1;
        int sourceIndex = wordIndex(fromIndex);
        // 判断是否 64 位对齐
        // fromIndex & BIT_INDEX_MASK = fromIndex & 63 = fromIndex % 64, 如果结果为 0 说明 fromIndex 正好是 64 的倍数
        boolean wordAligned = ((fromIndex & BIT_INDEX_MASK) == 0);

        // Process all words but the last word
        // 处理除最后一个之外的所有 word
        for (int i = 0; i < targetWords - 1; i++, sourceIndex++)
            result.words[i] = wordAligned ? words[sourceIndex] : (words[sourceIndex] >>> fromIndex) | (words[sourceIndex+1] << -fromIndex);

        // Process the last word
        long lastWordMask = WORD_MASK >>> -toIndex;
        result.words[targetWords - 1] =
            ((toIndex-1) & BIT_INDEX_MASK) < (fromIndex & BIT_INDEX_MASK)
            ? /* straddles source words */
            ((words[sourceIndex] >>> fromIndex) |
             (words[sourceIndex+1] & lastWordMask) << -fromIndex)
            :
            ((words[sourceIndex] & lastWordMask) >>> fromIndex);

        // Set wordsInUse correctly
        result.wordsInUse = targetWords;
        result.recalculateWordsInUse();
        result.checkInvariants();

        return result;
    }

    /**
     * Returns the index of the first bit that is set to {@code true}
     * that occurs on or after the specified starting index. If no such
     * bit exists then {@code -1} is returned.
     *
     * 返回在指定起始索引处或之后，第一个设置为 true 的位的索引。如果不存在这样的位，则返回 -1。
     *
     * <p>To iterate over the {@code true} bits in a {@code BitSet},
     * use the following loop:
     *
     *  <pre> {@code
     * for (int i = bs.nextSetBit(0); i >= 0; i = bs.nextSetBit(i+1)) {
     *     // operate on index i here
     *     if (i == Integer.MAX_VALUE) {
     *         break; // or (i+1) would overflow
     *     }
     * }}</pre>
     *
     * @param  fromIndex the index to start checking from (inclusive)
     * @return the index of the next set bit, or {@code -1} if there
     *         is no such bit
     * @throws IndexOutOfBoundsException if the specified index is negative
     * @since  1.4
     */
    public int nextSetBit(int fromIndex) {
        if (fromIndex < 0)
            throw new IndexOutOfBoundsException("fromIndex < 0: " + fromIndex);

        checkInvariants();

        int u = wordIndex(fromIndex);
        if (u >= wordsInUse)
            return -1;

        // 在第一个 word 中，砍掉 fromIndex 之前的所有位(从右到左计数)
        // 注意：只有第一个 word 需要掩码处理，后续 word 都是完整可用的
        long word = words[u] & (WORD_MASK << fromIndex);

        while (true) {
            if (word != 0)
                return (u * BITS_PER_WORD) + Long.numberOfTrailingZeros(word);
            if (++u == wordsInUse)  // 当前 word 全零 → 前进到下一个
                return -1;
            word = words[u];
        }
    }

    /**
     * Returns the index of the first bit that is set to {@code false}
     * that occurs on or after the specified starting index.
     *
     * 返回在指定起始索引处或之后，第一个设置为 false 的位的索引。
     *
     * @param  fromIndex the index to start checking from (inclusive)
     * @return the index of the next clear bit
     * @throws IndexOutOfBoundsException if the specified index is negative
     * @since  1.4
     */
    public int nextClearBit(int fromIndex) {
        // Neither spec nor implementation handle bitsets of maximal length.
        // See 4816253.
        if (fromIndex < 0)
            throw new IndexOutOfBoundsException("fromIndex < 0: " + fromIndex);

        checkInvariants();

        int u = wordIndex(fromIndex);
        if (u >= wordsInUse)
            return fromIndex;

        long word = ~words[u] & (WORD_MASK << fromIndex);

        while (true) {
            if (word != 0)
                return (u * BITS_PER_WORD) + Long.numberOfTrailingZeros(word);
            if (++u == wordsInUse)
                return wordsInUse * BITS_PER_WORD;
            word = ~words[u];
        }
    }

    /**
     * Returns the index of the nearest bit that is set to {@code true}
     * that occurs on or before the specified starting index.
     * If no such bit exists, or if {@code -1} is given as the
     * starting index, then {@code -1} is returned.
     *
     * <p>To iterate over the {@code true} bits in a {@code BitSet},
     * use the following loop:
     *
     *  <pre> {@code
     * for (int i = bs.length(); (i = bs.previousSetBit(i-1)) >= 0; ) {
     *     // operate on index i here
     * }}</pre>
     *
     * @param  fromIndex the index to start checking from (inclusive)
     * @return the index of the previous set bit, or {@code -1} if there
     *         is no such bit
     * @throws IndexOutOfBoundsException if the specified index is less
     *         than {@code -1}
     * @since  1.7
     */
    public int previousSetBit(int fromIndex) {
        if (fromIndex < 0) {
            if (fromIndex == -1)
                return -1;
            throw new IndexOutOfBoundsException(
                "fromIndex < -1: " + fromIndex);
        }

        checkInvariants();

        int u = wordIndex(fromIndex);
        if (u >= wordsInUse)
            return length() - 1;

        long word = words[u] & (WORD_MASK >>> -(fromIndex+1));

        while (true) {
            if (word != 0)
                return (u+1) * BITS_PER_WORD - 1 - Long.numberOfLeadingZeros(word);
            if (u-- == 0)
                return -1;
            word = words[u];
        }
    }

    /**
     * Returns the index of the nearest bit that is set to {@code false}
     * that occurs on or before the specified starting index.
     * If no such bit exists, or if {@code -1} is given as the
     * starting index, then {@code -1} is returned.
     *
     * @param  fromIndex the index to start checking from (inclusive)
     * @return the index of the previous clear bit, or {@code -1} if there
     *         is no such bit
     * @throws IndexOutOfBoundsException if the specified index is less
     *         than {@code -1}
     * @since  1.7
     */
    public int previousClearBit(int fromIndex) {
        if (fromIndex < 0) {
            if (fromIndex == -1)
                return -1;
            throw new IndexOutOfBoundsException(
                "fromIndex < -1: " + fromIndex);
        }

        checkInvariants();

        int u = wordIndex(fromIndex);
        if (u >= wordsInUse)
            return fromIndex;

        long word = ~words[u] & (WORD_MASK >>> -(fromIndex+1));

        while (true) {
            if (word != 0)
                return (u+1) * BITS_PER_WORD -1 - Long.numberOfLeadingZeros(word);
            if (u-- == 0)
                return -1;
            word = ~words[u];
        }
    }

    /**
     * Returns the "logical size" of this {@code BitSet}: the index of
     * the highest set bit in the {@code BitSet} plus one. Returns zero
     * if the {@code BitSet} contains no set bits.
     *
     * 返回此 BitSet 的“逻辑大小”：BitSet 中最高设置位的索引加一。如果 BitSet 不包含任何设置位，则返回零。
     *
     * @return the logical size of this {@code BitSet}
     * @since  1.2
     */
    public int length() {
        // BitSet 保证 words[wordsInUse - 1] != 0（由 recalculateWordsInUse() 维护），即最后一个有效 word 一定非零。这是公式成立的前提
        if (wordsInUse == 0)
            return 0;

        /**
         * BITS_PER_WORD * (wordsInUse - 1): 最后一个 word 之前的所有 word，每个贡献满 64 位
         * BITS_PER_WORD - Long.numberOfLeadingZeros(words[wordsInUse - 1]): 最后一个 word 内最高位 1 的索引 + 1
         */
        return BITS_PER_WORD * (wordsInUse - 1) +
            (BITS_PER_WORD - Long.numberOfLeadingZeros(words[wordsInUse - 1]));
    }

    /**
     * Returns true if this {@code BitSet} contains no bits that are set to {@code true}.
     *
     * 如果此 BitSet 中不包含任何设置为 true 的位，则返回 true
     *
     * @return boolean indicating whether this {@code BitSet} is empty
     * @since  1.4
     */
    public boolean isEmpty() {
        return wordsInUse == 0;
    }

    /**
     * Returns true if the specified {@code BitSet} has any bits set to
     * {@code true} that are also set to {@code true} in this {@code BitSet}.
     *
     * 如果指定的 BitSet 中存在任何在此 BitSet 中也设置为 true 的位，则返回 true。
     * 进行的是相对应的位进行&运算,只有两个BitSet相对应的位都为1时才返回true
     *
     * @param  set {@code BitSet} to intersect with
     * @return boolean indicating whether this {@code BitSet} intersects
     *         the specified {@code BitSet}
     * @since  1.4
     */
    public boolean intersects(BitSet set) {
        for (int i = Math.min(wordsInUse, set.wordsInUse) - 1; i >= 0; i--)
            if ((words[i] & set.words[i]) != 0)
                return true;
        return false;
    }

    /**
     * Returns the number of bits set to {@code true} in this {@code BitSet}.
     *
     * 返回此 BitSet 中设置为 true 的位的数量
     *
     * @return the number of bits set to {@code true} in this {@code BitSet}
     * @since  1.4
     */
    public int cardinality() {
        int sum = 0;
        for (int i = 0; i < wordsInUse; i++)
            sum += Long.bitCount(words[i]);
        return sum;
    }

    /**
     * Performs a logical <b>AND</b> of this target bit set with the
     * argument bit set. This bit set is modified so that each bit in it
     * has the value {@code true} if and only if it both initially
     * had the value {@code true} and the corresponding bit in the
     * bit set argument also had the value {@code true}.
     *
     * 将当前BitSet与给定的BitSet进行与运算,会修改当前BitSet
     *
     * @param set a bit set
     */
    public void and(BitSet set) {
        if (this == set)
            return;

        /**
         * 如果当前BitSet中的words比给定的BitSet长,那么就将当前BitSet中words中多余的部分清零,因为与运算中,多余的部分与给定的BitSet中对应的部分都是0,所以结果也应该是0
         */
        while (wordsInUse > set.wordsInUse)
            words[--wordsInUse] = 0;

        // Perform logical AND on words in common
        for (int i = 0; i < wordsInUse; i++)
            words[i] &= set.words[i];

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Performs a logical <b>OR</b> of this bit set with the bit set
     * argument. This bit set is modified so that a bit in it has the
     * value {@code true} if and only if it either already had the
     * value {@code true} or the corresponding bit in the bit set
     * argument has the value {@code true}.
     *
     * 将当前BitSet与给定的BitSet进行或运算,会修改当前BitSet
     *
     * @param set a bit set
     */
    public void or(BitSet set) {
        if (this == set)
            return;

        int wordsInCommon = Math.min(wordsInUse, set.wordsInUse);

        /**
         * 因为执行的是or操作,只需要在当前BitSet比给定的BitSet短时,需要进行扩容操作,以对其给定BitSet的长度
         */
        if (wordsInUse < set.wordsInUse) {
            ensureCapacity(set.wordsInUse);
            wordsInUse = set.wordsInUse;
        }

        // Perform logical OR on words in common
        for (int i = 0; i < wordsInCommon; i++)
            words[i] |= set.words[i];

        // Copy any remaining words
        if (wordsInCommon < set.wordsInUse) {
            // wordsInCommon < set.wordsInUse,说明当前BitSet比给定的BitSet短,所以需要将给定的BitSet中多余的部分拷贝到当前BitSet中
            System.arraycopy(set.words, wordsInCommon, words, wordsInCommon, wordsInUse - wordsInCommon);
        }

        // recalculateWordsInUse() is unnecessary
        checkInvariants();
    }

    /**
     * Performs a logical <b>XOR</b> of this bit set with the bit set
     * argument. This bit set is modified so that a bit in it has the
     * value {@code true} if and only if one of the following
     * statements holds:
     * <ul>
     * <li>The bit initially has the value {@code true}, and the
     *     corresponding bit in the argument has the value {@code false}.
     * <li>The bit initially has the value {@code false}, and the
     *     corresponding bit in the argument has the value {@code true}.
     * </ul>
     *
     * 将当前BitSet与给定的BitSet进行异或运算,会修改当前BitSet
     *
     * @param  set a bit set
     */
    public void xor(BitSet set) {
        int wordsInCommon = Math.min(wordsInUse, set.wordsInUse);

        if (wordsInUse < set.wordsInUse) {
            ensureCapacity(set.wordsInUse);
            wordsInUse = set.wordsInUse;
        }

        // Perform logical XOR on words in common
        for (int i = 0; i < wordsInCommon; i++)
            words[i] ^= set.words[i];

        /**
         * 两种情况:
         *   1) 如果wordsInUse < set.wordsInUse,说明当前BitSet比给定的BitSet短,所以需要将给定的BitSet中多余的部分拷贝到当前BitSet中(因为是异或操作,当前BitSet扩展的部分都是0,给定BitSet多余部分是什么值,异或之后的结果就是什么值,所以直接拷贝给定BitSet的多余部分即可)
         *   2) 如果wordsInUse >= set.wordsInUse,说明当前BitSet比给定的BitSet长,什么都不需要做
         */
        // Copy any remaining words
        if (wordsInCommon < set.wordsInUse) {
            // wordsInCommon < set.wordsInUse,说明当前BitSet比给定的BitSet短,所以需要将给定的BitSet中多余的部分拷贝到当前BitSet中
            System.arraycopy(set.words, wordsInCommon, words, wordsInCommon, set.wordsInUse - wordsInCommon);
        }

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Clears all of the bits in this {@code BitSet} whose corresponding
     * bit is set in the specified {@code BitSet}.
     *
     * @param  set the {@code BitSet} with which to mask this
     *         {@code BitSet}
     * @since  1.2
     */
    public void andNot(BitSet set) {
        // Perform logical (a & !b) on words in common
        for (int i = Math.min(wordsInUse, set.wordsInUse) - 1; i >= 0; i--)
            words[i] &= ~set.words[i];

        recalculateWordsInUse();
        checkInvariants();
    }

    /**
     * Returns the hash code value for this bit set. The hash code depends
     * only on which bits are set within this {@code BitSet}.
     *
     * <p>The hash code is defined to be the result of the following
     * calculation:
     *  <pre> {@code
     * public int hashCode() {
     *     long h = 1234;
     *     long[] words = toLongArray();
     *     for (int i = words.length; --i >= 0; )
     *         h ^= words[i] * (i + 1);
     *     return (int)((h >> 32) ^ h);
     * }}</pre>
     * Note that the hash code changes if the set of bits is altered.
     *
     * @return the hash code value for this bit set
     */
    public int hashCode() {
        long h = 1234;
        for (int i = wordsInUse; --i >= 0; )
            h ^= words[i] * (i + 1);

        return (int)((h >> 32) ^ h);
    }

    /**
     * Returns the number of bits of space actually in use by this
     * {@code BitSet} to represent bit values.
     * The maximum element in the set is the size - 1st element.
     *
     * @return the number of bits currently in this bit set
     */
    public int size() {
        return words.length * BITS_PER_WORD;
    }

    /**
     * Compares this object against the specified object.
     * The result is {@code true} if and only if the argument is
     * not {@code null} and is a {@code Bitset} object that has
     * exactly the same set of bits set to {@code true} as this bit
     * set. That is, for every nonnegative {@code int} index {@code k},
     * <pre>((BitSet)obj).get(k) == this.get(k)</pre>
     * must be true. The current sizes of the two bit sets are not compared.
     *
     * @param  obj the object to compare with
     * @return {@code true} if the objects are the same;
     *         {@code false} otherwise
     * @see    #size()
     */
    public boolean equals(Object obj) {
        if (!(obj instanceof BitSet))
            return false;
        if (this == obj)
            return true;

        BitSet set = (BitSet) obj;

        checkInvariants();
        set.checkInvariants();

        if (wordsInUse != set.wordsInUse)
            return false;

        // Check words in use by both BitSets
        for (int i = 0; i < wordsInUse; i++)
            if (words[i] != set.words[i])
                return false;

        return true;
    }

    /**
     * Cloning this {@code BitSet} produces a new {@code BitSet}
     * that is equal to it.
     * The clone of the bit set is another bit set that has exactly the
     * same bits set to {@code true} as this bit set.
     *
     * @return a clone of this bit set
     * @see    #size()
     */
    public Object clone() {
        if (! sizeIsSticky)
            trimToSize();

        try {
            BitSet result = (BitSet) super.clone();
            result.words = words.clone();
            result.checkInvariants();
            return result;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    /**
     * Attempts to reduce internal storage used for the bits in this bit set.
     * Calling this method may, but is not required to, affect the value
     * returned by a subsequent call to the {@link #size()} method.
     */
    private void trimToSize() {
        if (wordsInUse != words.length) {
            words = Arrays.copyOf(words, wordsInUse);
            checkInvariants();
        }
    }

    /**
     * Save the state of the {@code BitSet} instance to a stream (i.e.,
     * serialize it).
     */
    private void writeObject(ObjectOutputStream s)
        throws IOException {

        checkInvariants();

        if (! sizeIsSticky)
            trimToSize();

        ObjectOutputStream.PutField fields = s.putFields();
        fields.put("bits", words);
        s.writeFields();
    }

    /**
     * Reconstitute the {@code BitSet} instance from a stream (i.e.,
     * deserialize it).
     */
    private void readObject(ObjectInputStream s)
        throws IOException, ClassNotFoundException {

        ObjectInputStream.GetField fields = s.readFields();
        words = (long[]) fields.get("bits", null);

        // Assume maximum length then find real length
        // because recalculateWordsInUse assumes maintenance
        // or reduction in logical size
        wordsInUse = words.length;
        recalculateWordsInUse();
        sizeIsSticky = (words.length > 0 && words[words.length-1] == 0L); // heuristic
        checkInvariants();
    }

    /**
     * Returns a string representation of this bit set. For every index
     * for which this {@code BitSet} contains a bit in the set
     * state, the decimal representation of that index is included in
     * the result. Such indices are listed in order from lowest to
     * highest, separated by ",&nbsp;" (a comma and a space) and
     * surrounded by braces, resulting in the usual mathematical
     * notation for a set of integers.
     *
     * <p>Example:
     * <pre>
     * BitSet drPepper = new BitSet();</pre>
     * Now {@code drPepper.toString()} returns "{@code {}}".
     * <pre>
     * drPepper.set(2);</pre>
     * Now {@code drPepper.toString()} returns "{@code {2}}".
     * <pre>
     * drPepper.set(4);
     * drPepper.set(10);</pre>
     * Now {@code drPepper.toString()} returns "{@code {2, 4, 10}}".
     *
     * @return a string representation of this bit set
     */
    public String toString() {
        checkInvariants();

        int numBits = (wordsInUse > 128) ?
            cardinality() : wordsInUse * BITS_PER_WORD;
        StringBuilder b = new StringBuilder(6*numBits + 2);
        b.append('{');

        int i = nextSetBit(0);
        if (i != -1) {
            b.append(i);
            while (true) {
                if (++i < 0) break;
                if ((i = nextSetBit(i)) < 0) break;
                int endOfRun = nextClearBit(i);
                do { b.append(", ").append(i); }
                while (++i != endOfRun);
            }
        }

        b.append('}');
        return b.toString();
    }

    /**
     * Returns a stream of indices for which this {@code BitSet}
     * contains a bit in the set state. The indices are returned
     * in order, from lowest to highest. The size of the stream
     * is the number of bits in the set state, equal to the value
     * returned by the {@link #cardinality()} method.
     *
     * <p>The bit set must remain constant during the execution of the
     * terminal stream operation.  Otherwise, the result of the terminal
     * stream operation is undefined.
     *
     * @return a stream of integers representing set indices
     * @since 1.8
     */
    public IntStream stream() {
        class BitSetIterator implements PrimitiveIterator.OfInt {
            int next = nextSetBit(0);

            @Override
            public boolean hasNext() {
                return next != -1;
            }

            @Override
            public int nextInt() {
                if (next != -1) {
                    int ret = next;
                    next = nextSetBit(next+1);
                    return ret;
                } else {
                    throw new NoSuchElementException();
                }
            }
        }

        return StreamSupport.intStream(
                () -> Spliterators.spliterator(
                        new BitSetIterator(), cardinality(),
                        Spliterator.ORDERED | Spliterator.DISTINCT | Spliterator.SORTED),
                Spliterator.SIZED | Spliterator.SUBSIZED |
                        Spliterator.ORDERED | Spliterator.DISTINCT | Spliterator.SORTED,
                false);
    }
}
