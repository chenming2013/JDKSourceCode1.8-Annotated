package java.util;

import sun.misc.SharedSecrets;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;


/**
 * Resizable-array implementation of the <tt>List</tt> interface.  Implements
 * all optional list operations, and permits all elements, including
 * <tt>null</tt>.  In addition to implementing the <tt>List</tt> interface,
 * this class provides methods to manipulate the size of the array that is
 * used internally to store the list.  (This class is roughly equivalent to
 * <tt>Vector</tt>, except that it is unsynchronized.)
 *
 * <p>The <tt>size</tt>, <tt>isEmpty</tt>, <tt>get</tt>, <tt>set</tt>,
 * <tt>iterator</tt>, and <tt>listIterator</tt> operations run in constant
 * time.  The <tt>add</tt> operation runs in <i>amortized constant time</i>,
 * that is, adding n elements requires O(n) time.  All of the other operations
 * run in linear time (roughly speaking).  The constant factor is low compared
 * to that for the <tt>LinkedList</tt> implementation.
 *
 * <p>Each <tt>ArrayList</tt> instance has a <i>capacity</i>.  The capacity is
 * the size of the array used to store the elements in the list.  It is always
 * at least as large as the list size.  As elements are added to an ArrayList,
 * its capacity grows automatically.  The details of the growth policy are not
 * specified beyond the fact that adding an element has constant amortized
 * time cost.
 *
 * <p>An application can increase the capacity of an <tt>ArrayList</tt> instance
 * before adding a large number of elements using the <tt>ensureCapacity</tt>
 * operation.  This may reduce the amount of incremental reallocation.
 *
 * <p><strong>Note that this implementation is not synchronized.</strong>
 * If multiple threads access an <tt>ArrayList</tt> instance concurrently,
 * and at least one of the threads modifies the list structurally, it
 * <i>must</i> be synchronized externally.  (A structural modification is
 * any operation that adds or deletes one or more elements, or explicitly
 * resizes the backing array; merely setting the value of an element is not
 * a structural modification.)  This is typically accomplished by
 * synchronizing on some object that naturally encapsulates the list.
 *
 * If no such object exists, the list should be "wrapped" using the
 * {@link Collections#synchronizedList Collections.synchronizedList}
 * method.  This is best done at creation time, to prevent accidental
 * unsynchronized access to the list:<pre>
 *   List list = Collections.synchronizedList(new ArrayList(...));</pre>
 *
 * <p><a name="fail-fast">
 * The iterators returned by this class's {@link #iterator() iterator} and
 * {@link #listIterator(int) listIterator} methods are <em>fail-fast</em>:</a>
 * if the list is structurally modified at any time after the iterator is
 * created, in any way except through the iterator's own
 * {@link ListIterator#remove() remove} or
 * {@link ListIterator#add(Object) add} methods, the iterator will throw a
 * {@link ConcurrentModificationException}.  Thus, in the face of
 * concurrent modification, the iterator fails quickly and cleanly, rather
 * than risking arbitrary, non-deterministic behavior at an undetermined
 * time in the future.
 *
 * <p>Note that the fail-fast behavior of an iterator cannot be guaranteed
 * as it is, generally speaking, impossible to make any hard guarantees in the
 * presence of unsynchronized concurrent modification.  Fail-fast iterators
 * throw {@code ConcurrentModificationException} on a best-effort basis.
 * Therefore, it would be wrong to write a program that depended on this
 * exception for its correctness:  <i>the fail-fast behavior of iterators
 * should be used only to detect bugs.</i>
 *
 * <p>This class is a member of the
 * <a href="{@docRoot}/../technotes/guides/collections/index.html">
 * Java Collections Framework</a>.
 *
 * <p>
 * List接口可调整大小的数组实现。实现所有可选的List操作，并允许所有元素，包括null，元素可重复。除了列表接口外，该类提供了一种方法来操作该数组的大小来存储该列表中的数组的大小(这个类与Vector类的区别是没有对方法使用synchronized关键字)。
 * </p>
 * <p>
 * 方法size、isEmpty、get、set、iterator和listIterator的调用是常数时间的。添加删除的时间复杂度为O(N)。其他所有操作也都是线性时间复杂度。
 * 相比较于LinkedList,ArrayList的常数因子更小。那什么是常数因子呢？在算法分析中，我们通常使用大O符号来描述时间复杂度。大O符号忽略掉了具体的系数和常数项，只关注数据规模增长时的趋势。
 * 然而，在实际运行中，执行时间的公司通常是这样的：T(n) = C x f(n) + K 。其中f(n)是算法的增长函数(如n或logn)。C就是常数因子，它代表了执行基本操作所需的实际时间开销。
 * 这句话的核心含义是：虽然ArrayList和LinkedList在某些操作上的大O复杂度可能相同(例如访问元素都是O(1)或O(n),取决于具体操作),但ArrayList执行每个基本操作的实际耗时更短,开销更小。
 * </p>
 * <p>
 * 每个ArrayList都有容量，容量指的是ArrayList中数组能存储元素的最大值(也即开辟的数组的大小,注意数组的大小和实际存储元素的大小不是一个概念), 容量大小至少为List元素的长度，默认初始化为10。
 * 随着元素被添加到 ArrayList 中，它的容量会自动增长。增长策略的具体细节没有被说明，只知道添加一个元素的时间成本是常量的摊销时间。
 * </p>
 * <p>
 * 如果提前知道数组元素较多，也可以通过带初始容量的构造器初始化这个容量，可以在添加元素前通过调用ensureCapacity()方法提前增加容量以减小后期多次扩容的开销。
 * 这句话是什么意思呢？比如我们需要存储1000个元素,我们可以在创建ArrayList的时候就指定容量为1000,或者在创建默认10的ArrayList之后手动调用一次ensureCapacity方法将容量扩大到10000。
 * 如果不这样做,仅仅只是创建了一个10容量的ArrayList,随着元素不断被添加,ArrayList会不断的进行扩容, 想要达到能够存储1000个元素的要求就需要进行多次的扩容, 而每一次扩容会伴随着数组的拷贝, 所以这是耗费时间的。
 * </p>
 * <p>
 * 请注意，这个实现不是同步的。如果多个线程同时访问一个 ArrayList 实例，并且至少有一个线程对列表进行结构性的修改，必须在外部进行同步。（结构修改是指任何添加或删除一个或多个元素的操作，或明确地调整底层数组的大小；仅仅设置某个元素的值并不算结构修改。）
 * 这通常是通过在某个自然封装列表的对象上进行同步来完成的。如果不存在这样的对象，列表应使用 Collections.synchronizedList 方法进行“包装”。最好在创建时进行，以防止对列表的非同步访问。这句话是什么意思呢？
 * <ul>
 *     <li>
 *         1. 什么是“自然封装改列表的对象”？
 *     </li>
 *     在Java中,ArrayList实例本身就是一个对象。当你创建一个ArrayList时：ArrayList<String> list = new ArrayList<>();<br />
 *     这个list变量引用的对象就是“自然封装该列表的对象”。因为它内部持有数组（elementData），并且提供了add、remove等方法来操作这些数据。所以，<b>这个list对象本身就是最天然的锁对象(Monitor)</b>
 *     <li>
 *         2. 为什么要“在其上进行同步”？
 *     </li>
 *     ArrayList是线程不安全的。如果多个线程同时修改它（例如一个线程在添加元素，另一个线程在遍历或删除），可能会导致数据不一致，进而抛出ConcurrentModificationException异常，甚至程序崩溃。<br/>
 *     为了解决这个问题，Java建议使用synchronized关键字该列表的代码进行加锁。而锁住谁呢？文档建议锁住列表本身对象。
 *     <li>
 *         3. 具体代码实现
 *     </li>
 *     这句话对应的标准写法如下:<br/>
 *     方法一: 手动同步(推荐用于细粒度控制)<br/>
 *     <code>
 *         // 在访问 list 的代码块上，使用 list 对象作为锁
 *         synchronized(list) {
 *
 *         }
 *     </code><br/>
 *     在这里，synchronized (list) 中的 list 就是那个“自然封装该列表的对象”。任何想要修改或遍历这个列表的线程，都必须先获取这个 list 对象的监视器锁（Monitor Lock）。<br/>
 *     方法二: 使用 Collections.synchronizedList（官方推荐的包装方式）<br/>
 *     <code>
 *          // 创建时就包装好<br/>
 *          List<String> syncList = Collections.synchronizedList(new ArrayList<>());<br/>
 *
 *          // 使用时，syncList 内部会自动对每个方法调用进行 synchronized(this) 操作<br/>
 *          syncList.add("item");
 *     </code>
 * </ul>
 * </p>
 * <p>
 * 由此类的 iterator 和 listIterator 方法返回的迭代器是快速失败的：如果在迭代器创建之后的任何时间对列表进行了结构性修改，除了通过迭代器自身的 remove 或 add 方法以外，迭代器将抛出 ConcurrentModificationException。
 * 因此，在面临并发修改时，迭代器会迅速且干净地失败，而不是冒着在未来某个不确定时间发生任意、非确定性行为的风险。
 * </p>
 * <p>
 * 请注意，迭代器的快速失败行为不能得到保证，因为一般来说，在存在未同步的并发修改时，几乎不可能做出任何硬性保证。快速失败迭代器会在尽力而为的基础上抛出 ConcurrentModificationException。
 * 因此，编写一个依赖于此异常来保证正确性的程序是错误的：迭代器的快速失败行为应仅用于检测错误
 * </p>
 *
 * @author  Josh Bloch
 * @author  Neal Gafter
 * @see     Collection
 * @see     List
 * @see     LinkedList
 * @see     Vector
 * @since   1.2
 */

public class ArrayList<E> extends AbstractList<E>
        implements List<E>, RandomAccess, Cloneable, java.io.Serializable {
    private static final long serialVersionUID = 8683452581122892189L;

    /**
     * Default initial capacity.
     * 默认容量
     */
    private static final int DEFAULT_CAPACITY = 10;

    /**
     * Shared empty array instance used for empty instances.
     * 空的对象数组
     */
    private static final Object[] EMPTY_ELEMENTDATA = {};

    /**
     * Shared empty array instance used for default sized empty instances. We
     * distinguish this from EMPTY_ELEMENTDATA to know how much to inflate when
     * first element is added.
     * 默认的空数组
     * 无参构造函数创建的数组
     *
     * 注: EMPTY_ELEMENTDATA 与 DEFAULTCAPACITY_EMPTY_ELEMENTDATA 这两个变量的值看起来是一样的, 都是 “空数组{}”, 那为什么还要设置两个变量呢？
     * 答: 从值上这两个变量的确是一样的, ArrayList 用对象身份来区分创建方式:
     *      - DEFAULTCAPACITY_EMPTY_ELEMENTDATA：无参构造 new ArrayList<>() 使用。首次添加元素时，默认扩容到 10。;
     *      - EMPTY_ELEMENTDATA：显式指定初始容量为 0（new ArrayList<>(0)）时使用。首次添加元素时，通常只扩容到满足当前需求的容量，例如首次添加时扩到 1;
     *    因此，两个哨兵数组让 ArrayList 能在尚未分配实际存储空间时，仍记住用户选择的是默认容量还是明确的零容量。
     */
    private static final Object[] DEFAULTCAPACITY_EMPTY_ELEMENTDATA = {};

    /**
     * The array buffer into which the elements of the ArrayList are stored.
     * The capacity of the ArrayList is the length of this array buffer. Any
     * empty ArrayList with elementData == DEFAULTCAPACITY_EMPTY_ELEMENTDATA
     * will be expanded to DEFAULT_CAPACITY when the first element is added.
     * 存放数据的数组的缓存变量，不可序列化
     */
    transient Object[] elementData;

    /**
     * 元素数量
     *
     * @serial
     */
    private int size;

    /**
     * Constructs an empty list with the specified initial capacity.
     * 带有容量initialCapacity的构造方法
     *
     * @param initialCapacity 初始容量列表的初始容量
     * @throws IllegalArgumentException 如果指定容量为负
     */
    public ArrayList(int initialCapacity) {
        // 如果初始化时ArrayList大小大于0
        if (initialCapacity > 0) {
            // new一个该大小的object数组赋给elementData
            this.elementData = new Object[initialCapacity];
        } else if (initialCapacity == 0) {// 如果大小为0
            // 将空数组赋给elementData
            this.elementData = EMPTY_ELEMENTDATA;
        } else {// 小于0
            // 则抛出IllegalArgumentException异常
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
    }

    /**
     * 不带参数的构造方法
     */
    public ArrayList() {
        // 直接将空数组赋给elementData
        this.elementData = DEFAULTCAPACITY_EMPTY_ELEMENTDATA;
    }

    /**
     * 带参数Collection的构造方法
     *
     * @param c 其元素将被放入此列表中的集合
     * @throws NullPointerException 如果指定的集合是空的
     */
    public ArrayList(Collection<? extends E> c) {
        elementData = c.toArray();
        if ((size = elementData.length) != 0) {
            // c.toarray可能（错误地）不返回对象[]（见JAVA BUG编号6260652）
            if (elementData.getClass() != Object[].class) {
                elementData = Arrays.copyOf(elementData, size, Object[].class);
            }
        } else {
            // 使用空数组
            this.elementData = EMPTY_ELEMENTDATA;
        }
    }

    /**
     * Trims the capacity of this ArrayList instance to be the list's current size. An application can use this operation to minimize the storage of an ArrayList instance.
     * 因为容量常常会大于实际元素的数量。内存紧张时，可以调用该方法删除预留的位置，调整容量为元素实际数量。
     * 如果确定不会再有元素添加进来时也可以调用该方法来节约空间
     */
    public void trimToSize() {
        modCount++;
        // 如果size小于length
        if (size < elementData.length) {
            // 重新将elementData设置大小为size
            elementData = (size == 0)
                    ? EMPTY_ELEMENTDATA
                    : Arrays.copyOf(elementData, size);
        }
    }

    /**
     * Increases the capacity of this ArrayList instance, if necessary, to ensure that it can hold at least the number of elements specified by the minimum capacity argument.
     * Params: minCapacity – the desired minimum capacity
     *
     * 如果有必要，增加此 ArrayList 实例的容量，以确保它至少可以容纳由最小容量参数指定的元素数量。
     * @param minCapacity 表示希望数组至少能容纳多少个元素
     */
    public void ensureCapacity(int minCapacity) {
        /*
            这行代码的核心目的是区分 new ArrayList()（默认无参构造）与 new ArrayList(0)（显式指定容量为 0）这两种空列表状态，防止无参构造的 ArrayList 在首次扩容时退化成小于默认容量（10）的小数组。
            - 避免“反向缩容”语义: 无参构造的 ArrayList 在未添加元素时虽然物理长度为 0，但逻辑容量是 10。minExpand = DEFAULT_CAPACITY 保证外部调用 ensureCapacity(小于10的值) 时，不会把它初始化成一个比 10 还小的数组。
            - 省去多余判断: 当 elementData 已经不是 DEFAULTCAPACITY_EMPTY_ELEMENTDATA 时，将 minExpand 设为 0，把真正的扩容门槛交给内层的 minCapacity > elementData.length 去判断即可。
         */
        int minExpand = (elementData != DEFAULTCAPACITY_EMPTY_ELEMENTDATA)
                // any size if not default element table
                ? 0
                // larger than default for default empty table. It's already
                // supposed to be at default size.
                : DEFAULT_CAPACITY;
        //若参数大于预设的容量，在使用该参数进一步设置数组容量
        if (minCapacity > minExpand) {
            ensureExplicitCapacity(minCapacity);
        }
    }

    /**
     * 计算最小容量
     */
    private static int calculateCapacity(Object[] elementData, int minCapacity) {
        /*
            当使用无参的new ArrayList进行构造的时候, elementData 会赋值为 DEFAULTCAPACITY_EMPTY_ELEMENTDATA, 这也隐含着/约定俗成表示elementData在首次添加的时候会扩容为容量为10
            这里判断如果elementData等于DEFAULTCAPACITY_EMPTY_ELEMENTDATA,那么就要确保容量不会小于10(DEFAULT_CAPACITY),即不会缩容,所以就是比大小Math.max(DEFAULT_CAPACITY, minCapacity)
            如果elementData不是DEFAULTCAPACITY_EMPTY_ELEMENTDATA,那么你想扩容多少就多少
         */
        if (elementData == DEFAULTCAPACITY_EMPTY_ELEMENTDATA) {
            return Math.max(DEFAULT_CAPACITY, minCapacity);
        }
        return minCapacity;
    }

    /**
     * 扩容
     * @param minCapacity
     */
    private void ensureCapacityInternal(int minCapacity) {
        ensureExplicitCapacity(calculateCapacity(elementData, minCapacity));
    }

    /**
     * 判断是否需要扩容
     *
     * @param minCapacity
     */
    private void ensureExplicitCapacity(int minCapacity) {
        modCount++;

        // 如果最小需要空间比elementData的内存空间要大，则需要扩容
        if (minCapacity - elementData.length > 0)
            grow(minCapacity);
    }

    /**
     * The maximum size of array to allocate. Some VMs reserve some header words in an array. Attempts to allocate larger arrays may result in OutOfMemoryError: Requested array size exceeds VM limit
     * 要分配的数组最大大小。一些虚拟机会在数组中保留一些头部字。尝试分配更大的数组可能会导致 OutOfMemoryError：请求的数组大小超出虚拟机限制
     */
    private static final int MAX_ARRAY_SIZE = Integer.MAX_VALUE - 8;

    /**
     * Increases the capacity to ensure that it can hold at least the number of elements specified by the minimum capacity argument.
     * 扩容，以确保它可以至少持有由参数指定的元素的数目
     *
     * @param minCapacity 所需的最小容量
     */
    private void grow(int minCapacity) {
        // 获取到ArrayList中elementData数组的内存空间长度
        int oldCapacity = elementData.length;
        // 扩容至原来的1.5倍
        int newCapacity = oldCapacity + (oldCapacity >> 1);
        // 再判断一下新数组的容量够不够，够了就直接使用这个长度创建新数组，
        // 不够就将数组长度设置为需要的长度
        if (newCapacity - minCapacity < 0)
            newCapacity = minCapacity;
        //若预设值大于默认的最大值检查是否溢出
        if (newCapacity - MAX_ARRAY_SIZE > 0)
            newCapacity = hugeCapacity(minCapacity);
        // 调用Arrays.copyOf方法将elementData数组指向新的内存空间时newCapacity的连续空间
        // 并将elementData的数据复制到新的内存空间
        elementData = Arrays.copyOf(elementData, newCapacity);
    }

    /**
     * 检查是否溢出，若没有溢出，返回最大整数值(java中的int为4字节，所以最大为0x7fffffff)或默认最大值
     *
     * @param minCapacity
     * @return
     */
    private static int hugeCapacity(int minCapacity) {
        /*
            主要是从 addAll 方法进入的调用,传进来的minCapacity可能会溢出
            addAll方法中有这一段代码:
            <p>ensureCapacityInternal(size + numNew);</p>
         */
        if (minCapacity < 0)   //溢出
            throw new OutOfMemoryError();
        return (minCapacity > MAX_ARRAY_SIZE) ? Integer.MAX_VALUE : MAX_ARRAY_SIZE;
    }

    /**
     * Returns the number of elements in this list.
     * <p>
     * 返回ArrayList的大小
     * </p>
     *
     * @return ArrayList中的元素数量
     */
    public int size() {
        return size;
    }

    /**
     * Returns <tt>true</tt> if this list contains no elements.
     *
     * <p>
     * 返回是否为空
     * </p>
     *
     * @return true 如果ArrayList中无元素
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns <tt>true</tt> if this list contains the specified element.
     * More formally, returns <tt>true</tt> if and only if this list contains
     * at least one element <tt>e</tt> such that <tt>(o==null&nbsp;?&nbsp;e==null&nbsp;:&nbsp;o.equals(e))</tt>.
     *
     * <p>
     * 如果此列表包含指定的元素，则返回 true。更正式地说，当且仅当此列表至少包含一个元素 e，使得 (o==null ? e==null : o.equals(e)) 时，才返回 true
     * </p>
     *
     * @param o 检测o是否为ArrayList中元素
     * @return true 如果ArrayList中包含o元素
     */
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }


    /**
     * Returns the index of the first occurrence of the specified element
     * in this list, or -1 if this list does not contain the element.
     * More formally, returns the lowest index <tt>i</tt> such that
     * <tt>(o==null&nbsp;?&nbsp;get(i)==null&nbsp;:&nbsp;o.equals(get(i)))</tt>,
     * or -1 if there is no such index.
     *
     * <p>
     * 返回此列表中指定元素首次出现的索引，如果此列表不包含该元素，则返回 -1。更正式地说，返回最低索引 i，使得 (o==null ? get(i)==null : o.equals(get(i)))，如果不存在这样的索引，则返回 -1
     * </p>
     *
     * @param o 传入的值
     * @return
     */
    public int indexOf(Object o) {
        if (o == null) {
            for (int i = 0; i < size; i++)
                if (elementData[i] == null)
                    return i;
        } else {
            for (int i = 0; i < size; i++)
                if (o.equals(elementData[i]))
                    return i;
        }
        return -1;
    }

    /**
     * Returns the index of the last occurrence of the specified element
     * in this list, or -1 if this list does not contain the element.
     * More formally, returns the highest index <tt>i</tt> such that
     * <tt>(o==null&nbsp;?&nbsp;get(i)==null&nbsp;:&nbsp;o.equals(get(i)))</tt>,
     * or -1 if there is no such index.
     *
     * <p>
     * 返回指定元素在此列表中最后一次出现的索引，如果此列表不包含该元素，则返回 -1。更正式地说，返回最大的索引 i，使得 (o==null ? get(i)==null : o.equals(get(i)))，如果没有这样的索引，则返回 -1
     * </p>
     */
    public int lastIndexOf(Object o) {
        if (o == null) {
            for (int i = size - 1; i >= 0; i--)
                if (elementData[i] == null)
                    return i;
        } else {
            for (int i = size - 1; i >= 0; i--)
                if (o.equals(elementData[i]))
                    return i;
        }
        return -1;
    }

    /**
     * Returns a shallow copy of this <tt>ArrayList</tt> instance.  (The elements themselves are not copied.)
     *
     * <p>
     *     重写Object类的clone()方法。返回本对象的浅拷贝副本。
     *     注意这是浅拷贝,打个比方:
     *     原始的ArrayList origin中存放的是5个Student对象,那么origin中的elementData数组中每个元素里面就存放了5个指向Student对象的地址
     *     而拷贝副本ArrayList copy 确实是新建了一个ArrayList,并且copy中的elementData数组也是使用Arrays.copyOf(elementData, size)的方法创建了新的
     *     但是两个elementData数组中都是指向相同对象的地址,所以还是浅拷贝
     * </p>
     *
     * @return a clone of this <tt>ArrayList</tt> instance
     */
    public Object clone() {
        try {
            // 调用父类(翻看源码可见是Object类)的clone方法得到一个ArrayList副本
            ArrayList<?> v = (ArrayList<?>) super.clone();
            // 调用Arrays类的copyOf，将ArrayList的elementData数组赋值给副本的elementData数组
            v.elementData = Arrays.copyOf(elementData, size);
            v.modCount = 0;
            // 返回副本v
            return v;
        } catch (CloneNotSupportedException e) {
            // this shouldn't happen, since we are Cloneable
            throw new InternalError(e);
        }
    }

    /**
     * Returns an array containing all of the elements in this list in proper sequence (from first to last element).
     *
     * <p>The returned array will be "safe" in that no references to it are
     * maintained by this list.  (In other words, this method must allocate
     * a new array).  The caller is thus free to modify the returned array.
     *
     * <p>This method acts as bridge between array-based and collection-based APIs.
     *
     * <p>
     *     返回一个数组，包含此列表中按正确顺序（从第一个到最后一个元素）的所有元素。
     * </p>
     * <p>
     *     返回的数组将是“安全的”，因为该列表不会保留对它的任何引用。（换句话说，这个方法必须分配一个新的数组）。因此调用者可以自由修改返回的数组。
     * </p>
     * <p>
     *     这个方法充当基于数组的 API 和基于集合的 API 之间的桥梁。
     * </p>
     *
     * @return an array containing all of the elements in this list in proper sequence
     */
    public Object[] toArray() {
        return Arrays.copyOf(elementData, size);
    }

    /**
     * Returns an array containing all of the elements in this list in proper
     * sequence (from first to last element); the runtime type of the returned
     * array is that of the specified array.  If the list fits in the
     * specified array, it is returned therein.  Otherwise, a new array is
     * allocated with the runtime type of the specified array and the size of
     * this list.
     *
     * <p>If the list fits in the specified array with room to spare
     * (i.e., the array has more elements than the list), the element in
     * the array immediately following the end of the collection is set to
     * <tt>null</tt>.  (This is useful in determining the length of the
     * list <i>only</i> if the caller knows that the list does not contain
     * any null elements.)
     *
     * @param a the array into which the elements of the list are to
     *          be stored, if it is big enough; otherwise, a new array of the
     *          same runtime type is allocated for this purpose.
     * @return an array containing the elements of the list
     * @throws ArrayStoreException if the runtime type of the specified array
     *         is not a supertype of the runtime type of every element in
     *         this list
     * @throws NullPointerException if the specified array is null
     *
     * <p>
     *     返回一个数组，其中包含此列表中的所有元素，按正确的顺序排列（从第一个元素到最后一个元素）；返回数组的运行时类型为指定数组的类型。
     *     如果列表能装入指定的数组，则该数组将被返回。否则，将分配一个新的数组，其运行时类型为指定数组的类型，大小为此列表的大小。
     * </p>
     * <p>
     *     如果列表可以放入指定的数组且有多余空间（即数组的元素比列表多），则数组中紧跟集合末尾的元素将被设置为 null。（仅当调用者知道列表不包含任何 null 元素时，这在确定列表长度时才有用。）
     * </p>
     *
     * @param a 如果它的长度大的话，列表元素将存储在这个数组中; 否则，将为此分配一个相同运行时类型的新数组。
     * @return 一个包含ArrayList元素的数组
     * @throws ArrayStoreException  将与数组类型不兼容的值赋值给数组元素时抛出的异常
     * @throws NullPointerException 数组为空
     */
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        /*
            要注意一下: 调用方(调用这里toArray方法的地方)传入的数组a的长度可能大于当前对象(ArrayList)的size,可能小于当前对象(ArrayList)的size。
            所以下面分了两种情况:
                1) a.length < size, 即传入的数组装不下当前ArrayList的数据,那么就会新开辟一个数组, 并不会把数据放入传入的数组中。
                   传入数组的目的就只是为了确定数组中元素的类型, 所以这种情况我们通常传入长度为0的数组list.toArray(new String[0]);
                2) a.length >= size, 即传入的数组能装下当前ArrayList的数组,那么就会使用传入的数组a。
                   当将ArrayList中的元素全部拷贝到数组a中之后,我们怎么能够知道究竟是拷贝了多少个元素呢？
                   所以为了解决这个问题, Java特意将拷贝完之后的下一个位置设为null(a[size]=null),
                   但是要注意: 这种方法仅仅针对ArrayList中没有null元素的情况起作用

         */
        if (a.length < size) {
            // 创建一个新的a的运行时类型数组，内容不变
            return (T[]) Arrays.copyOf(elementData, size, a.getClass());
        }
        System.arraycopy(elementData, 0, a, 0, size);
        // a.length > size 的时候才会设置, 如果a.length恰好等于size,就没有必要设置a[size]=null了。
        if (a.length > size) {
            a[size] = null;
        }
        return a;
    }


    /**
     * 返回指定位置的值，因为是数组，所以速度特别快(随机索引)
     *
     * @param index
     * @return
     */
    @SuppressWarnings("unchecked")
    E elementData(int index) {
        return (E) elementData[index];
    }

    /**
     * Returns the element at the specified position in this list.
     *
     * <p>
     * 返回指定位置的值，但是会先检查这个位置数否超出数组长度
     * <p/>
     *
     * @param index 要返回的元素的索引
     * @return ArrayList中指定位置的元素
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public E get(int index) {
        // 检查是否越界
        rangeCheck(index);
        // 返回ArrayList的elementData数组index位置的元素
        return elementData(index);
    }

    /**
     * Replaces the element at the specified position in this list with the specified element.
     *
     * <p>
     * 在指定位置设置一个新值，并返回之前的旧值，会检查这个位置是否超出数组长度
     * </p>
     *
     * @param index   要替换的元素的索引
     * @param element 要存储在指定位置的元素
     * @return 之前在指定位置的元素
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public E set(int index, E element) {
        // 检查是否越界
        rangeCheck(index);
        // 调用elementData(index)获取到当前位置的值
        E oldValue = elementData(index);
        // 将element赋值到ArrayList的elementData数组的第index位置
        elementData[index] = element;
        return oldValue;
    }

    /**
     * Appends the specified element to the end of this list.
     * 添加一个值，首先会确保容量
     *
     * @param e 要添加到此列表中的元素
     * @return <tt>true</tt> (as specified by {@link Collection#add})
     */
    public boolean add(E e) {
        // 扩容
        ensureCapacityInternal(size + 1);  // Increments modCount!!
        // 将e赋值给elementData的size+1的位置
        elementData[size++] = e;
        return true;
    }

    /**
     * Replaces the element at the specified position in this list with the specified element.
     *
     * <p>
     * 在ArrayList的index位置，添加元素element，会检查添加的位置和容量
     * </p>
     *
     * @param index   指定元素将被插入的索引
     * @param element 要插入的元素
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public void add(int index, E element) {
        // 判断index是否越界
        rangeCheckForAdd(index);
        // 扩容
        ensureCapacityInternal(size + 1);  // Increments modCount!!
        //public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
        //src:源数组； srcPos:源数组要复制的起始位置； dest:目的数组； destPos:目的数组放置的起始位置； length:复制的长度
        // 将elementData从index位置开始，复制到elementData的index+1开始的连续空间
        System.arraycopy(elementData, index, elementData, index + 1,
                size - index);
        // 在elementData的index位置赋值element
        elementData[index] = element;
        // ArrayList的大小加一
        size++;
    }

    /**
     * Removes the element at the specified position in this list. Shifts any subsequent elements to the left (subtracts one from their indices)
     *
     * <p>
     * 移除此列表中指定位置的元素。被移除元素右边的元素都需要向左移动以保持数组元素相邻的特性
     * 在ArrayList的移除index位置的元素,会检查添加的位置，返回之前的值
     * </p>
     *
     * @param index 要删除的元素的索引
     * @return 从ArrayList中删除的元素
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public E remove(int index) {
        // 判断是否越界
        rangeCheck(index);

        modCount++;
        // 读取旧值
        E oldValue = elementData(index);
        // 获取index位置开始到最后一个位置的个数
        int numMoved = size - index - 1;
        if (numMoved > 0)
            // 将elementData数组index+1位置开始拷贝到elementData从index开始的空间
            System.arraycopy(elementData, index + 1, elementData, index,
                    numMoved);
        // 使size-1 ，设置elementData的size位置为空，让GC来清理内存空间。
        // 注意: 这里所说的清理内存空间,并不是说数组的空间,ArrayList只有扩容操作,没有缩容操作
        // 这里所说的清理内存空间是指被移除元素右边都向左移动了一位,size变成了size-1,原先的size的位置可能存储的是一个指向对象的指针,这里把size的位置置为null,解除对对象的引用,GC的时候就能够回收这个对象了
        elementData[--size] = null; //便于垃圾回收器回收

        return oldValue;
    }

    /**
     * Removes the first occurrence of the specified element from this list, if it is present. If the list does not contain the element, it is unchanged. More formally, removes the element with the lowest index i such that (o==null ? get(i)==null : o.equals(get(i))) (if such an element exists).
     * Returns true if this list contained the specified element (or equivalently, if this list changed as a result of the call).
     *
     * <p>
     * 从此列表中删除指定元素的第一次出现（如果存在的话）。如果列表不包含该元素，则列表保持不变。更正式地说，删除索引最小的元素 i，使得 (o==null ? get(i)==null : o.equals(get(i)))（如果存在这样的元素）。如果此列表包含指定元素（或者等效地，如果此次调用导致列表发生了变化），则返回 true。
     * </p>
     * @param o 要从该列表中删除的元素（如果存在）
     * @return true 如果这个列表包含指定的元素
     */
    public boolean remove(Object o) {
        if (o == null) {
            for (int index = 0; index < size; index++)
                if (elementData[index] == null) {
                    fastRemove(index);
                    return true;
                }
        } else {
            for (int index = 0; index < size; index++)
                if (o.equals(elementData[index])) {
                    fastRemove(index);
                    return true;
                }
        }
        return false;
    }


    /**
     * Private remove method that skips bounds checking and does not return the value removed.
     *
     * <p>
     * 私有的 remove 方法，跳过边界检查且不返回被移除的值。
     * 快速删除指定位置的值，之所以叫快速，应该是不需要检查和返回值，因为只内部使用
     * </p>
     * @param index
     */
    private void fastRemove(int index) {
        modCount++;
        int numMoved = size - index - 1;
        if (numMoved > 0)
            System.arraycopy(elementData, index + 1, elementData, index, numMoved);
        // 使size-1 ，设置elementData的size位置为空，让GC来清理内存空间
        // 注意: 这里所说的清理内存空间,并不是说数组的空间,ArrayList只有扩容操作,没有缩容操作
        // 这里所说的清理内存空间是指被移除元素右边都向左移动了一位,size变成了size-1,原先的size的位置可能存储的是一个指向对象的指针,这里把size的位置置为null,解除对对象的引用,GC的时候就能够回收这个对象了
        elementData[--size] = null; //便于垃圾回收器回收
    }

    /**
     * Removes all of the elements from this list. The list will be empty after this call returns.
     *
     * <p>
     * 清空数组，把每一个值设为null,方便垃圾回收(不同于reset，数组默认大小有改变的话不会重置)
     * 这里为了GC能够回收数组中每一个元素指向的对象,所以每一个元素都置为null了,但有的语言/地方只简单的将size设为0,不清空数组的内容
     * </p>
     */
    public void clear() {
        modCount++;

        //便于垃圾回收器回收
        for (int i = 0; i < size; i++)
            elementData[i] = null;
        //把size设置为0，以便我们不会浏览到null值的内存空间
        size = 0;
    }

    /**
     * Appends all of the elements in the specified collection to the end of this list, in the order that they are returned by the specified collection's Iterator.
     * The behavior of this operation is undefined if the specified collection is modified while the operation is in progress. (This implies that the behavior of this call is undefined if the specified collection is this list, and this list is nonempty.)
     *
     * <p>
     * 将指定集合中的所有元素按指定集合的迭代器返回的顺序追加到此列表的末尾。
     * 如果在操作进行过程中修改了指定的集合，则此操作的行为未定义。（这意味着，如果指定的集合是此列表且此列表非空，则此调用的行为未定义。）
     * </p>
     *
     * @param c 包含要添加到此列表中的元素的集合
     * @return true 如果该列表因添加而改变
     * @throws NullPointerException 如果指定的集合是空的
     */
    public boolean addAll(Collection<? extends E> c) {
        // 将c转换为数组a
        Object[] a = c.toArray();
        // 获取a占的内存空间长度赋值给numNew
        int numNew = a.length;
        // 扩容至size + numNew
        ensureCapacityInternal(size + numNew);  // Increments modCount
        // 将a从第0位开始拷贝至elementData的size位开始(在这个操作之前,elementData数组已经扩容了,新扩容的位置为:[size,size+numNew))，拷贝长度为numNew
        System.arraycopy(a, 0, elementData, size, numNew);
        // 将size增加numNew
        size += numNew;
        // 如果c为空，返回false，c不为空，返回true
        return numNew != 0;
    }

    /**
     * Inserts all of the elements in the specified collection into this list, starting at the specified position.
     * Shifts the element currently at that position (if any) and any subsequent elements to the right (increases their indices).
     * The new elements will appear in the list in the order that they are returned by the specified collection's iterator
     *
     * <p>
     * 将指定集合中的所有元素从当前ArrayList的指定位置(index)开始插入
     * 从第index位开始，将c全部拷贝到ArrayList,若要添加的集合为空返回false.
     * </p>
     * @param index 在哪个索引处插入指定集合中的第一个元素
     * @param c     包含要添加到此列表中的元素的集合
     * @return true 如果该列表因添加而改变
     * @throws IndexOutOfBoundsException {@inheritDoc}
     * @throws NullPointerException      如果指定的集合是空的
     */
    public boolean addAll(int index, Collection<? extends E> c) {
        // 判断index大于size或者是小于0,如果是，则抛出IndexOutOfBoundsException异常
        rangeCheckForAdd(index);
        // 将c转换为数组a
        Object[] a = c.toArray();
        int numNew = a.length;
        // 扩容至size + numNew
        ensureCapacityInternal(size + numNew);  // Increments modCount
        // 获取需要添加的个数
        int numMoved = size - index;
        if (numMoved > 0) {
            // 假如c要插入的位置(index)在ArrayList的中间,因为已经在上面的代码(ensureCapacityInternal)中将ArrayList的数组确保了容量
            // 所以这一句就是将ArrayList中数组从index位置开始的元素复制到(index+numNew)的位置,么从index到index+numNew位置就是为了c中的元素留位置
            System.arraycopy(elementData, index, elementData, index + numNew, numMoved);
        }
        // 将c中的元素复制到ArrayList中从index到index+numNew的位置
        System.arraycopy(a, 0, elementData, index, numNew);
        size += numNew;
        return numNew != 0;
    }

    /**
     * Removes from this list all of the elements whose index is between fromIndex, inclusive, and toIndex, exclusive.
     * Shifts any succeeding elements to the left (reduces their index). This call shortens the list by (toIndex - fromIndex) elements. (If toIndex==fromIndex, this operation has no effect.)
     *
     * <p>
     * 从此列表中移除所有索引在 fromIndex（包含）到 toIndex（不包含）之间的元素。将之后的元素向左移动（减小它们的索引）。
     * 此操作会使列表缩短 (toIndex - fromIndex) 个元素。（如果 toIndex==fromIndex，则此操作无效果。）
     * </p>
     *
     * @throws IndexOutOfBoundsException if {@code fromIndex} or
     *                                   {@code toIndex} is out of range
     *                                   ({@code fromIndex < 0 ||
     *                                   fromIndex >= size() ||
     *                                   toIndex > size() ||
     *                                   toIndex < fromIndex})
     */
    protected void removeRange(int fromIndex, int toIndex) {
        modCount++;
        // 这是指elementData被删除指定范围的元素之后,从右边需要移动到左边的元素的个数
        int numMoved = size - toIndex;
        System.arraycopy(elementData, toIndex, elementData, fromIndex, numMoved);

        //便于垃圾回收期回收
        int newSize = size - (toIndex - fromIndex);
        for (int i = newSize; i < size; i++) {
            elementData[i] = null;
        }
        size = newSize;
    }

    /**
     * Checks if the given index is in range.  If not, throws an appropriate
     * runtime exception.  This method does *not* check if the index is
     * negative: It is always used immediately prior to an array access,
     * which throws an ArrayIndexOutOfBoundsException if index is negative.
     *
     * <p>
     * 检查给定的索引是否在范围内。如果不在范围内，则抛出相应的运行时异常。此方法不会检查索引是否为负数：它总是在数组访问之前立即使用，如果索引为负数，则会抛出 ArrayIndexOutOfBoundsException。
     * </p>
     */
    private void rangeCheck(int index) {
        // 如果下标超过ArrayList的数组长度
        if (index >= size)
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
    }

    /**
     * A version of rangeCheck used by add and addAll.
     *
     * <p>
     * 检查是否溢出
     * </p>
     */
    private void rangeCheckForAdd(int index) {
        if (index > size || index < 0)
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
    }

    /**
     * 抛出的异常的详情
     */
    private String outOfBoundsMsg(int index) {
        return "Index: " + index + ", Size: " + size;
    }

    /**
     * Removes from this list all of its elements that are contained in the specified collection.
     *
     * <p>
     * 从此列表中移除所有包含在指定集合中的元素。
     * 说人话就是: 如果指定集合c中的元素在当前对象ArrayList中也存在,那么就删除对象ArrayList中的这个元素
     * </p>
     *
     * @param c 包含要从此列表中移除的元素的集合
     * @return {@code true} 如果该列表因移除而改变
     * @throws ClassCastException   if the class of an element of this list
     *                              is incompatible with the specified collection
     *                              (<a href="Collection.html#optional-restrictions">optional</a>)
     * @throws NullPointerException if this list contains a null element and the
     *                              specified collection does not permit null elements
     *                              (<a href="Collection.html#optional-restrictions">optional</a>),
     *                              or if the specified collection is null
     * @see Collection#contains(Object)
     */
    public boolean removeAll(Collection<?> c) {
        // 如果c为空，则抛出空指针异常
        Objects.requireNonNull(c);
        // 调用batchRemove移除c中的元素
        return batchRemove(c, false);
    }

    /**
     * 仅保留指定集合c中的元素
     *
     * @param c collection containing elements to be retained in this list
     * @return {@code true} if this list changed as a result of the call
     * @throws ClassCastException   if the class of an element of this list
     *                              is incompatible with the specified collection
     *                              (<a href="Collection.html#optional-restrictions">optional</a>)
     * @throws NullPointerException if this list contains a null element and the
     *                              specified collection does not permit null elements
     *                              (<a href="Collection.html#optional-restrictions">optional</a>),
     *                              or if the specified collection is null
     * @see Collection#contains(Object)
     */
    public boolean retainAll(Collection<?> c) {
        Objects.requireNonNull(c);
        // 调用batchRemove保留c中的元素
        return batchRemove(c, true);
    }

    /**
     * 根据complement值，将ArrayList中包含c中元素的元素删除或者保留
     *
     * @param c
     * @param complement true时从数组保留指定集合中元素的值，为false时从数组删除指定集合中元素的值。
     * @return 数组中重复的元素都会被删除(而不是仅删除一次或几次)，有任何删除操作都会返回true
     */
    private boolean batchRemove(Collection<?> c, boolean complement) {
        // 当前对象中存储元素的数组
        final Object[] elementData = this.elementData;
        // 定义一个r，一个w，两个同时右移
        // r表示对elementData进行遍历时的下标位置,也就是read的意思
        // w表示要插入elementData数组的下标位置,也就是write的意思
        int r = 0, w = 0;
        boolean modified = false;
        try {
            // r先右移
            for (; r < size; r++)
                // 如果c中不包含elementData[r]这个元素
                /*
                    现在有两个集合ArrayList和c,假设complement为false,表示要删除ArrayList中的元素
                    现在我们运行几个步骤,就可以知道下面代码的作用:
                        第一次循环:
                            (r=0,w=0)
                            假设ArrayList中下标为r位置的元素不在c集合中存在,那么下面的if判断就会进去,此时执行elementData[w=0]=elementData[r=0],并且w+1
                            结果: ArrayList中下标为w=0位置的元素保留,符合不满足就保留的条件
                        第二次循环:
                            (r=1,w=1)
                            假设ArrayList中下标为r位置的元素在c集合中存在,那么下面的if判断就不会进去,此时w还是1
                            结果: ArratList中下标为w=1位置的元素既没有保留也没有被覆盖(其实是等待后面的操作)
                        第三次循环:
                            (r=2,w=1)
                            假设ArrayList中下标为r位置的元素在c集合中存在,那么下面的if判断就不会进去,此时w还是1
                            结果: ArratList中下标为w=1位置的元素既没有保留也没有被覆盖(其实是等待后面的操作)
                        第四次循环:
                            (r=3,w=1)
                            假设ArrayList中下标为r位置的元素不在c集合中存在,那么下面的if判断就会进去,此时执行elementData[w=1]=elementData[r=3],并且w+1
                            结果: elementData中下标为1位置的元素被下标为3位置的元素覆盖了,这就相当于elementData中下标为1和2位置的元素被删除了
                        第五次循环:
                            ......
                 */
                if (c.contains(elementData[r]) == complement) {
                    // 则直接将r位置的元素赋值给w位置的元素，w自增
                    elementData[w++] = elementData[r];
                }
        } finally {
            // 防止抛出异常导致上面r的右移过程没完成
            /*
                这段代码主要处理 c.contains(...) 在遍历过程中抛出异常的情况。
                正常遍历结束时 r == size，不会进入这段逻辑。若在 r 位置发生异常，r 及其之后的元素还没处理；之前保留的元素已经紧凑地写到 [0, w)。因此这里把未处理的后缀 [r, size) 搬到 w 后面, 避免异常导致这些元素丢失, 然后用 w += size - r 更新保留元素总数。后续代码会清空尾部并更新 size, 之后异常仍会继续抛出。
                例如 size=6、r=3、w=2 时，前面处理后留下两个元素; 这段代码把原索引 3..5 的元素复制到 2..4，将 w 更新为 5, 于是列表保持有效, 包含已处理后保留的元素和未处理的元素。
             */
            if (r != size) {
                // 将r未右移完成的位置的元素赋值给w右边位置的元素
                System.arraycopy(elementData, r, elementData, w, size - r);
                // 修改w值增加size-r
                w += size - r;
            }
            // 如果有被覆盖掉的元素，则将w后面的元素都赋值为null
            if (w != size) {
                // clear to let GC do its work
                for (int i = w; i < size; i++)
                    elementData[i] = null;
                modCount += size - w;//改变的次数
                //新的大小为保留的元素的个数
                size = w;
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Save the state of the ArrayList instance to a stream (that is, serialize it).
     *
     * <p>
     * 保存数组实例的状态到一个流（即序列化）。写入过程数组被更改会抛出异常
     * </p>
     *
     * @serialData The length of the array backing the <tt>ArrayList</tt>
     * instance is emitted (int), followed by all of its elements
     * (each an <tt>Object</tt>) in the proper order.
     */
    private void writeObject(java.io.ObjectOutputStream s)
            throws java.io.IOException {
        // Write out element count, and any hidden stuff
        int expectedModCount = modCount;
        //执行默认的反序列化/序列化过程。将当前类的非静态和非瞬态字段写入此流
        s.defaultWriteObject();

        // 写入大小
        s.writeInt(size);

        // 按顺序写入所有元素
        for (int i = 0; i < size; i++) {
            s.writeObject(elementData[i]);
        }

        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    /**
     * 从流中重构ArrayList实例（即反序列化）。
     */
    private void readObject(java.io.ObjectInputStream s)
            throws java.io.IOException, ClassNotFoundException {
        elementData = EMPTY_ELEMENTDATA;

        // 执行默认的序列化/反序列化过程
        s.defaultReadObject();

        // 读入数组长度
        s.readInt(); // ignored

        if (size > 0) {
            // 像clone()方法 ，但根据大小而不是容量分配数组
            int capacity = calculateCapacity(elementData, size);
            SharedSecrets.getJavaOISAccess().checkArray(s, Object[].class, capacity);
            ensureCapacityInternal(size);

            Object[] a = elementData;
            //读入所有元素
            for (int i = 0; i < size; i++) {
                a[i] = s.readObject();
            }
        }
    }

    /**
     * Returns a list iterator over the elements in this list (in proper sequence), starting at the specified position in the list. The specified index indicates the first element that would be returned by an initial call to next. An initial call to previous would return the element with the specified index minus one.
     *
     * <p>
     * 返回此列表中元素的列表迭代器（按正确顺序），从列表中指定的位置开始。指定的索引表示初始调用 next 时将返回的第一个元素。初始调用 previous 将返回索引减一的元素。
     * </p>
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public ListIterator<E> listIterator(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Index: " + index);
        return new ListItr(index);
    }

    /**
     * 返回一个ListIterator对象，ListItr为ArrayList的一个内部类，其实现了ListIterator<E> 接口
     *
     * @see #listIterator(int)
     */
    public ListIterator<E> listIterator() {
        return new ListItr(0);
    }

    /**
     * 返回一个Iterator对象，Itr为ArrayList的一个内部类，其实现了Iterator<E>接口
     *
     * @return an iterator over the elements in this list in proper sequence
     */
    public Iterator<E> iterator() {
        return new Itr();
    }

    /**
     * 通用的迭代器实现
     */
    private class Itr implements Iterator<E> {
        int cursor;       //游标，下一个元素的索引，默认初始化为0
        /**
         * 上次访问的元素的位置
         * Iterator接口要求不能连续执行多次remove操作,所以就有这样一个表明
         *  1) 当我们在正在执行遍历操作的时候,lastRet表示的就是上一次返回的元素的下标
         *  2) 当我们执行了remove操作:
         *      2.1) 会先检查lastRet是否为-1,如果为-1就抛出异常IllegalStateException; 如果不为-1, 就执行正常的删除操作;
         *      2.2) 然后会将lastRet置为-1,
         */
        int lastRet = -1;
        int expectedModCount = modCount;//迭代过程不运行修改数组，否则就抛出异常

        //是否还有下一个
        public boolean hasNext() {
            return cursor != size;
        }

        //下一个元素
        @SuppressWarnings("unchecked")
        public E next() {
            checkForComodification();//检查数组是否被修改
            int i = cursor;
            if (i >= size)
                throw new NoSuchElementException();
            Object[] elementData = ArrayList.this.elementData;
            if (i >= elementData.length)
                throw new ConcurrentModificationException();
            cursor = i + 1;//向后移动游标
            return (E) elementData[lastRet = i];//设置访问的位置并返回这个值
        }

        //删除元素
        public void remove() {
            if (lastRet < 0)
                throw new IllegalStateException();
            checkForComodification();//检查数组是否被修改

            try {
                ArrayList.this.remove(lastRet);
                cursor = lastRet;
                lastRet = -1;
                expectedModCount = modCount;
            } catch (IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }

        @Override
        @SuppressWarnings("unchecked")
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            final int size = ArrayList.this.size;
            int i = cursor;
            if (i >= size) {
                return;
            }
            final Object[] elementData = ArrayList.this.elementData;
            if (i >= elementData.length) {
                throw new ConcurrentModificationException();
            }
            while (i != size && modCount == expectedModCount) {
                consumer.accept((E) elementData[i++]);
            }
            // update once at end of iteration to reduce heap write traffic
            cursor = i;
            lastRet = i - 1;
            checkForComodification();
        }

        //检查数组是否被修改
        final void checkForComodification() {
            if (modCount != expectedModCount)
                throw new ConcurrentModificationException();
        }
    }

    /**
     * ListIterator迭代器实现
     */
    private class ListItr extends Itr implements ListIterator<E> {
        ListItr(int index) {
            super();
            cursor = index;
        }

        public boolean hasPrevious() {
            return cursor != 0;
        }

        public int nextIndex() {
            return cursor;
        }

        public int previousIndex() {
            return cursor - 1;
        }

        @SuppressWarnings("unchecked")
        public E previous() {
            checkForComodification();
            /**
             * 注意: 这里看起来先把cursor-1赋值给了 i, 然后又把 i 赋值给了 cursor, 好像可以直接使用 cursor--, 而后使用 cursor 进行操作
             *       但是这里是不能这样操作的,因为如果直接使用cursor--,那么cursor的值就已经被减了,后面会对下标进行校验,如果校验不通过是会抛出异常的,
             *       但此时我们早已将cursor减1了,这就不对了。
             *       这里的做法是使用i进行试探,如果i通过了校验,之后就可以把i赋值给cursor
             */
            int i = cursor - 1;
            if (i < 0)
                throw new NoSuchElementException();
            Object[] elementData = ArrayList.this.elementData;
            if (i >= elementData.length)
                throw new ConcurrentModificationException();
            cursor = i;
            return (E) elementData[lastRet = i];
        }

        /**
         * 设置的是上一个返回的位置的元素
         */
        public void set(E e) {
            if (lastRet < 0)
                throw new IllegalStateException();
            checkForComodification();

            try {
                ArrayList.this.set(lastRet, e);
            } catch (IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }

        public void add(E e) {
            checkForComodification();

            try {
                int i = cursor;
                ArrayList.this.add(i, e);
                cursor = i + 1;
                lastRet = -1;
                expectedModCount = modCount;
            } catch (IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /**
     * Returns a view of the portion of this list between the specified
     * {@code fromIndex}, inclusive, and {@code toIndex}, exclusive.  (If
     * {@code fromIndex} and {@code toIndex} are equal, the returned list is
     * empty.)  The returned list is backed by this list, so non-structural
     * changes in the returned list are reflected in this list, and vice-versa.
     * The returned list supports all of the optional list operations.
     * <p>
     * <p>This method eliminates the need for explicit range operations (of
     * the sort that commonly exist for arrays).  Any operation that expects
     * a list can be used as a range operation by passing a subList view
     * instead of a whole list.  For example, the following idiom
     * removes a range of elements from a list:
     * <pre>
     *      list.subList(from, to).clear();
     * </pre>
     * Similar idioms may be constructed for {@link #indexOf(Object)} and
     * {@link #lastIndexOf(Object)}, and all of the algorithms in the
     * {@link Collections} class can be applied to a subList.
     * <p>
     * <p>The semantics of the list returned by this method become undefined if
     * the backing list (i.e., this list) is <i>structurally modified</i> in
     * any way other than via the returned list.  (Structural modifications are
     * those that change the size of this list, or otherwise perturb it in such
     * a fashion that iterations in progress may yield incorrect results.)
     *
     *
     * <p>
     * ArrayList.subList(fromIndex, toIndex) 返回的是原列表中一段范围的视图（view），不是一份独立的新列表。
     * 对视图的修改会影响原列表,并且不建议对原列表进行结构性修改,因为修改原列表的结构,导致在操作子列表的时候可能抛出ConcurrentModificationException
     * </p>
     *
     * <p>
     * 返回此列表中指定 fromIndex（包含）到 toIndex（不包含）之间部分的视图。（如果 fromIndex 和 toIndex 相等，则返回的列表为空。）返回的列表由此列表支持，因此返回列表中的非结构性更改会反映在此列表中，反之亦然。返回的列表支持所有可选的列表操作。
     * </p>
     * <p>
     * 该方法消除了对显式范围操作（类似于数组中常见的操作）的需求。任何期望接收列表的操作都可以通过传入子列表视图（而非整个列表）来作为范围操作使用。例如，以下惯用写法可从列表中移除指定范围的元素:
     *       list. subList(from, to).clear();
     * 类似的惯用写法也可用于 indexOf(Object) 和 lastIndexOf(Object)，并且 Collections 类中的所有算法均可应用于子列表。
     * </p>
     * <p>
     * 如果底层列表（即此列表）通过除返回列表之外的任何方式进行了结构性修改，则此方法返回的列表的语义将变得未定义。（结构性修改是指改变此列表大小的操作，或以其他可能使正在进行的迭代产生不正确结果的方式干扰列表的操作。）
     * </p>
     *
     * @throws IndexOutOfBoundsException {@inheritDoc}
     * @throws IllegalArgumentException  {@inheritDoc}
     */
    public List<E> subList(int fromIndex, int toIndex) {
        subListRangeCheck(fromIndex, toIndex, size);
        return new SubList(this, 0, fromIndex, toIndex);
    }

    /**
     * 安全检查
     *
     * @param fromIndex
     * @param toIndex
     * @param size
     */
    static void subListRangeCheck(int fromIndex, int toIndex, int size) {
        if (fromIndex < 0)
            throw new IndexOutOfBoundsException("fromIndex = " + fromIndex);
        if (toIndex > size)
            throw new IndexOutOfBoundsException("toIndex = " + toIndex);
        if (fromIndex > toIndex)
            throw new IllegalArgumentException("fromIndex(" + fromIndex +
                    ") > toIndex(" + toIndex + ")");
    }

    /**
     * 子数组
     */
    private class SubList extends AbstractList<E> implements RandomAccess {
        private final AbstractList<E> parent;
        private final int parentOffset;
        private final int offset;
        int size;

        SubList(AbstractList<E> parent,
                int offset, int fromIndex, int toIndex) {
            this.parent = parent;
            this.parentOffset = fromIndex;
            this.offset = offset + fromIndex;
            this.size = toIndex - fromIndex;
            this.modCount = ArrayList.this.modCount;
        }

        public E set(int index, E e) {
            rangeCheck(index);
            checkForComodification();
            E oldValue = ArrayList.this.elementData(offset + index);
            ArrayList.this.elementData[offset + index] = e;
            return oldValue;
        }

        public E get(int index) {
            rangeCheck(index);
            checkForComodification();
            return ArrayList.this.elementData(offset + index);
        }

        public int size() {
            checkForComodification();
            return this.size;
        }

        public void add(int index, E e) {
            rangeCheckForAdd(index);
            checkForComodification();
            parent.add(parentOffset + index, e);
            this.modCount = parent.modCount;
            this.size++;
        }

        public E remove(int index) {
            rangeCheck(index);
            checkForComodification();
            E result = parent.remove(parentOffset + index);
            this.modCount = parent.modCount;
            this.size--;
            return result;
        }

        protected void removeRange(int fromIndex, int toIndex) {
            checkForComodification();
            parent.removeRange(parentOffset + fromIndex, parentOffset + toIndex);
            this.modCount = parent.modCount;
            this.size -= toIndex - fromIndex;
        }

        public boolean addAll(Collection<? extends E> c) {
            return addAll(this.size, c);
        }

        public boolean addAll(int index, Collection<? extends E> c) {
            rangeCheckForAdd(index);
            int cSize = c.size();
            if (cSize == 0)
                return false;

            checkForComodification();
            parent.addAll(parentOffset + index, c);
            this.modCount = parent.modCount;
            this.size += cSize;
            return true;
        }

        public Iterator<E> iterator() {
            return listIterator();
        }

        public ListIterator<E> listIterator(final int index) {
            checkForComodification();
            rangeCheckForAdd(index);
            final int offset = this.offset;

            return new ListIterator<E>() {
                int cursor = index;
                int lastRet = -1;
                int expectedModCount = ArrayList.this.modCount;

                public boolean hasNext() {
                    return cursor != SubList.this.size;
                }

                @SuppressWarnings("unchecked")
                public E next() {
                    checkForComodification();
                    int i = cursor;
                    if (i >= SubList.this.size)
                        throw new NoSuchElementException();
                    Object[] elementData = ArrayList.this.elementData;
                    if (offset + i >= elementData.length)
                        throw new ConcurrentModificationException();
                    cursor = i + 1;
                    return (E) elementData[offset + (lastRet = i)];
                }

                public boolean hasPrevious() {
                    return cursor != 0;
                }

                @SuppressWarnings("unchecked")
                public E previous() {
                    checkForComodification();
                    int i = cursor - 1;
                    if (i < 0)
                        throw new NoSuchElementException();
                    Object[] elementData = ArrayList.this.elementData;
                    if (offset + i >= elementData.length)
                        throw new ConcurrentModificationException();
                    cursor = i;
                    return (E) elementData[offset + (lastRet = i)];
                }

                @SuppressWarnings("unchecked")
                public void forEachRemaining(Consumer<? super E> consumer) {
                    Objects.requireNonNull(consumer);
                    final int size = SubList.this.size;
                    int i = cursor;
                    if (i >= size) {
                        return;
                    }
                    final Object[] elementData = ArrayList.this.elementData;
                    if (offset + i >= elementData.length) {
                        throw new ConcurrentModificationException();
                    }
                    while (i != size && modCount == expectedModCount) {
                        consumer.accept((E) elementData[offset + (i++)]);
                    }
                    // update once at end of iteration to reduce heap write traffic
                    lastRet = cursor = i;
                    checkForComodification();
                }

                public int nextIndex() {
                    return cursor;
                }

                public int previousIndex() {
                    return cursor - 1;
                }

                public void remove() {
                    if (lastRet < 0)
                        throw new IllegalStateException();
                    checkForComodification();

                    try {
                        SubList.this.remove(lastRet);
                        cursor = lastRet;
                        lastRet = -1;
                        expectedModCount = ArrayList.this.modCount;
                    } catch (IndexOutOfBoundsException ex) {
                        throw new ConcurrentModificationException();
                    }
                }

                public void set(E e) {
                    if (lastRet < 0)
                        throw new IllegalStateException();
                    checkForComodification();

                    try {
                        ArrayList.this.set(offset + lastRet, e);
                    } catch (IndexOutOfBoundsException ex) {
                        throw new ConcurrentModificationException();
                    }
                }

                public void add(E e) {
                    checkForComodification();

                    try {
                        int i = cursor;
                        SubList.this.add(i, e);
                        cursor = i + 1;
                        lastRet = -1;
                        expectedModCount = ArrayList.this.modCount;
                    } catch (IndexOutOfBoundsException ex) {
                        throw new ConcurrentModificationException();
                    }
                }

                final void checkForComodification() {
                    if (expectedModCount != ArrayList.this.modCount)
                        throw new ConcurrentModificationException();
                }
            };
        }

        /**
         * 返回指定范围的子数组
         *
         * @param fromIndex
         * @param toIndex
         * @return
         */
        public List<E> subList(int fromIndex, int toIndex) {
            subListRangeCheck(fromIndex, toIndex, size);
            return new SubList(this, offset, fromIndex, toIndex);
        }

        private void rangeCheck(int index) {
            if (index < 0 || index >= this.size)
                throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }

        private void rangeCheckForAdd(int index) {
            if (index < 0 || index > this.size)
                throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }

        private String outOfBoundsMsg(int index) {
            return "Index: " + index + ", Size: " + this.size;
        }

        private void checkForComodification() {
            if (ArrayList.this.modCount != this.modCount)
                throw new ConcurrentModificationException();
        }

        public Spliterator<E> spliterator() {
            checkForComodification();
            return new ArrayListSpliterator<E>(ArrayList.this, offset,
                    offset + this.size, this.modCount);
        }
    }

    @Override
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        final int expectedModCount = modCount;
        @SuppressWarnings("unchecked") final E[] elementData = (E[]) this.elementData;
        final int size = this.size;
        for (int i = 0; modCount == expectedModCount && i < size; i++) {
            action.accept(elementData[i]);
        }
        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    /**
     * Creates a <em><a href="Spliterator.html#binding">late-binding</a></em>
     * and <em>fail-fast</em> {@link Spliterator} over the elements in this
     * list.
     * <p>
     * <p>The {@code Spliterator} reports {@link Spliterator#SIZED},
     * {@link Spliterator#SUBSIZED}, and {@link Spliterator#ORDERED}.
     * Overriding implementations should document the reporting of additional
     * characteristic values.
     *
     * <p>
     * 在此列表的元素上创建一个延迟绑定且快速失败的 Spliterator。
     * </p>
     * <p>
     * 该 Spliterator 报告具有以下特性：Spliterator.SIZED、Spliterator.SUBSIZED 和 Spliterator.ORDERED。重写实现时，应文档化说明是否报告了其他额外的特性值
     * </p>
     *
     * @return a {@code Spliterator} over the elements in this list
     * @since 1.8
     */
    @Override
    public Spliterator<E> spliterator() {
        return new ArrayListSpliterator<>(this, 0, -1, 0);
    }

    /**
     * Index-based split-by-two, lazily initialized Spliterator
     */
    static final class ArrayListSpliterator<E> implements Spliterator<E> {

        /**
         * 如果ArrayLists是不可变的，或者在结构上不可变（不添加，删除等），我们可以用Arrays.spliterator实现它们的分割器。
         * 相反，我们在遍历期间检测到尽可能多的干扰而不会影响性能。
         * 我们主要依靠modCounts。这些不能保证检测到并发冲突，有时对线程内干扰过于保守，但在实践中检测到足够的问题是值得的。
         * 为了实现这一点，我们
         * （1）懒惰地初始化fence和expectedModCount，直到我们需要提交到我们正在检查的状态的最后一点;从而提高精度。
         * （这不适用于SubLists，它会使用当前非惰性值的分割符）。
         * （2）我们在forEach（对性能最敏感的方法）结束时只执行一次ConcurrentModificationException检查。
         * 当使用forEach（而不是迭代器）时，我们通常只能在行为之后检测干扰，而不是之前。
         * 进一步的CME触发检查适用于所有其他可能的违反假设的情况，例如null或过小的elementData数组，因为它的大小（）只能由于干扰而发生。
         * 这允许forEach的内循环在没有任何进一步检查的情况下运行，并且简化了lambda分辨率。虽然这需要进行多次检查，但请注意，在list.stream（）。
         * forEach（a）的常见情况中，除forEach本身之外，不会执行任何检查或其他计算。其他较少使用的方法无法利用这些优化的大部分优势。
         */

        private final ArrayList<E> list;
        private int index; // current index, modified on advance/split
        private int fence; // -1 until used; then one past last index
        private int expectedModCount; // initialized when fence set

        /**
         * Create new spliterator covering the given  range
         */
        ArrayListSpliterator(ArrayList<E> list, int origin, int fence,
                             int expectedModCount) {
            this.list = list; // OK if null unless traversed
            this.index = origin;
            this.fence = fence;
            this.expectedModCount = expectedModCount;
        }

        private int getFence() { // initialize fence to size on first use
            int hi; // (a specialized variant appears in method forEach)
            ArrayList<E> lst;
            if ((hi = fence) < 0) {
                if ((lst = list) == null)
                    hi = fence = 0;
                else {
                    expectedModCount = lst.modCount;
                    hi = fence = lst.size;
                }
            }
            return hi;
        }

        public ArrayListSpliterator<E> trySplit() {
            int hi = getFence(), lo = index, mid = (lo + hi) >>> 1;
            return (lo >= mid) ? null : // divide range in half unless too small
                    new ArrayListSpliterator<E>(list, lo, index = mid,
                            expectedModCount);
        }

        public boolean tryAdvance(Consumer<? super E> action) {
            if (action == null)
                throw new NullPointerException();
            int hi = getFence(), i = index;
            if (i < hi) {
                index = i + 1;
                @SuppressWarnings("unchecked") E e = (E) list.elementData[i];
                action.accept(e);
                if (list.modCount != expectedModCount)
                    throw new ConcurrentModificationException();
                return true;
            }
            return false;
        }

        public void forEachRemaining(Consumer<? super E> action) {
            int i, hi, mc; // hoist accesses and checks from loop
            ArrayList<E> lst;
            Object[] a;
            if (action == null)
                throw new NullPointerException();
            if ((lst = list) != null && (a = lst.elementData) != null) {
                if ((hi = fence) < 0) {
                    mc = lst.modCount;
                    hi = lst.size;
                } else
                    mc = expectedModCount;
                if ((i = index) >= 0 && (index = hi) <= a.length) {
                    for (; i < hi; ++i) {
                        @SuppressWarnings("unchecked") E e = (E) a[i];
                        action.accept(e);
                    }
                    if (lst.modCount == mc)
                        return;
                }
            }
            throw new ConcurrentModificationException();
        }

        public long estimateSize() {
            return (long) (getFence() - index);
        }

        public int characteristics() {
            return Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED;
        }
    }

    @Override
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        // figure out which elements are to be removed
        // any exception thrown from the filter predicate at this stage
        // will leave the collection unmodified
        int removeCount = 0;
        final BitSet removeSet = new BitSet(size);
        final int expectedModCount = modCount;
        final int size = this.size;
        for (int i = 0; modCount == expectedModCount && i < size; i++) {
            @SuppressWarnings("unchecked")
            final E element = (E) elementData[i];
            if (filter.test(element)) {
                removeSet.set(i);
                removeCount++;
            }
        }
        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }

        // shift surviving elements left over the spaces left by removed elements
        final boolean anyToRemove = removeCount > 0;
        if (anyToRemove) {
            final int newSize = size - removeCount;
            // i是读指针, 在源数组中扫描"存活元素"的下标
            // j是写指针, 指向"存活元素"在新数组中的下标
            // 搬动存活的元素
            for (int i = 0, j = 0; (i < size) && (j < newSize); i++, j++) {
                // removeSet中: 1=要删除, 0=要保留
                // 从 i 开始找第一个"要保留"的下标
                i = removeSet.nextClearBit(i);
                elementData[j] = elementData[i];
            }
            // 清理尾部引用（防内存泄漏）
            for (int k = newSize; k < size; k++) {
                elementData[k] = null;  // Let gc do its work
            }
            this.size = newSize;
            if (modCount != expectedModCount) {
                throw new ConcurrentModificationException();
            }
            modCount++;
        }

        return anyToRemove;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void replaceAll(UnaryOperator<E> operator) {
        Objects.requireNonNull(operator);
        final int expectedModCount = modCount;
        final int size = this.size;
        for (int i = 0; modCount == expectedModCount && i < size; i++) {
            elementData[i] = operator.apply((E) elementData[i]);
        }
        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        modCount++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void sort(Comparator<? super E> c) {
        final int expectedModCount = modCount;
        Arrays.sort((E[]) elementData, 0, size, c);
        if (modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        modCount++;
    }
}
