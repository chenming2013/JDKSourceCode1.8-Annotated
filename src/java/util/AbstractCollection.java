/*
 * Copyright (c) 1997, 2013, Oracle and/or its affiliates. All rights reserved.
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

/**
 * This class provides a skeletal implementation of the <tt>Collection</tt>
 * interface, to minimize the effort required to implement this interface. <p>
 *
 * To implement an unmodifiable collection, the programmer needs only to
 * extend this class and provide implementations for the <tt>iterator</tt> and
 * <tt>size</tt> methods.  (The iterator returned by the <tt>iterator</tt>
 * method must implement <tt>hasNext</tt> and <tt>next</tt>.)<p>
 *
 * To implement a modifiable collection, the programmer must additionally
 * override this class's <tt>add</tt> method (which otherwise throws an
 * <tt>UnsupportedOperationException</tt>), and the iterator returned by the
 * <tt>iterator</tt> method must additionally implement its <tt>remove</tt>
 * method.<p>
 *
 * The programmer should generally provide a void (no argument) and
 * <tt>Collection</tt> constructor, as per the recommendation in the
 * <tt>Collection</tt> interface specification.<p>
 *
 * The documentation for each non-abstract method in this class describes its
 * implementation in detail.  Each of these methods may be overridden if
 * the collection being implemented admits a more efficient implementation.<p>
 *
 * This class is a member of the
 * <a href="{@docRoot}/../technotes/guides/collections/index.html">
 * Java Collections Framework</a>.
 *
 * <p>
 * 此类提供了 Collection 接口的骨架实现，以最小化实现该接口所需的工作量
 * </p>
 * <p>
 * 要实现一个不可修改的集合，程序员只需要扩展这个类并提供 iterator 和 size 方法的实现。（iterator 方法返回的迭代器必须实现 hasNext 和 next。）
 * </p>
 * <p>
 * 要实现一个可修改的集合，程序员还必须重写该类的 add 方法（否则该方法会抛出 UnsupportedOperationException），并且由 iterator 方法返回的迭代器还必须实现其 remove 方法
 * </p>
 * <p>
 * 根据 Collection 接口规范的建议，程序员通常应提供一个 void（无参数）构造函数和 Collection 构造函数。
 * </p>
 * <p>
 * 本类中每个非抽象方法的文档都详细描述了其实现。若所实现的集合允许更高效的实现，则这些方法中的每一个都可以被重写。
 * </p>
 *
 * @author  Josh Bloch
 * @author  Neal Gafter
 * @see Collection
 * @since 1.2
 */

public abstract class AbstractCollection<E> implements Collection<E> {
    /**
     * Sole constructor.  (For invocation by subclass constructors, typically
     * implicit.)
     */
    protected AbstractCollection() {
    }

    // Query Operations

    /**
     * Returns an iterator over the elements contained in this collection.
     *
     * 返回该集合中元素的迭代器。
     *
     * @return an iterator over the elements contained in this collection
     */
    public abstract Iterator<E> iterator();

    // 返回集合中元素的数量
    public abstract int size();

    /**
     * {@inheritDoc}
     *
     * 如果此集合不包含任何元素，则返回 true
     * 这个实现返回 size() == 0。
     *
     * <p>This implementation returns <tt>size() == 0</tt>.
     */
    public boolean isEmpty() {
        return size() == 0;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over the elements in the collection,
     * checking each element in turn for equality with the specified element.
     *
     * <p>
     * 如果此集合包含指定元素，则返回 true。更正式地说，当且仅当此集合包含至少一个元素 e，使得 (o==null ? e==null : o.equals(e)) 时，返回 true。
     * </p>
     * <p>
     * 此实现遍历集合中的元素，依次检查每个元素是否与指定元素相等
     * </p>
     *
     * @throws ClassCastException   {@inheritDoc}
     * @throws NullPointerException {@inheritDoc}
     */
    public boolean contains(Object o) {
        Iterator<E> it = iterator();
        if (o==null) {
            while (it.hasNext())
                if (it.next()==null)
                    return true;
        } else {
            while (it.hasNext())
                if (o.equals(it.next()))
                    return true;
        }
        return false;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation returns an array containing all the elements
     * returned by this collection's iterator, in the same order, stored in
     * consecutive elements of the array, starting with index {@code 0}.
     * The length of the returned array is equal to the number of elements
     * returned by the iterator, even if the size of this collection changes
     * during iteration, as might happen if the collection permits
     * concurrent modification during iteration.  The {@code size} method is
     * called only as an optimization hint; the correct result is returned
     * even if the iterator returns a different number of elements.
     *
     * <p>This method is equivalent to:
     *
     *  <pre> {@code
     * List<E> list = new ArrayList<E>(size());
     * for (E e : this)
     *     list.add(e);
     * return list.toArray();
     * }</pre>
     *
     * <p>
     * 返回包含此集合中所有元素的数组。如果此集合对其元素通过迭代器返回的顺序作出任何保证，则此方法必须以相同的顺序返回这些元素。
     * </p>
     * <p>
     * 返回的数组将是“安全的”，因为此集合不会保留对它的任何引用。（换句话说，即使此集合由数组支持，该方法也必须分配一个新数组）。因此，调用者可以自由修改返回的数组。
     * </p>
     * <p>
     * 这种方法充当了基于数组的 API 和基于集合的 API 之间的桥梁.
     * </p>
     * <p>
     * 此实现返回一个数组，该数组包含由此集合的迭代器返回的所有元素，顺序相同，存储在数组的连续元素中，从索引 0 开始。返回的数组长度等于迭代器返回的元素数量，即使在迭代过程中此集合的大小发生变化（如果集合允许在迭代期间进行并发修改，可能会发生这种情况）。size 方法仅作为优化提示调用；即使迭代器返回的元素数量不同，也会返回正确的结果。
     * </p>
     */
    public Object[] toArray() {
        // Estimate size of array; be prepared to see more or fewer elements
        Object[] r = new Object[size()];
        Iterator<E> it = iterator();
        for (int i = 0; i < r.length; i++) {
            if (! it.hasNext()) { // fewer elements than expected
                // 这里之所以再次拷贝, 是因为发现元素比自己预料中的少,那么开辟的r数组个数就不对,需要重新开辟一个新数组,容量为i
                return Arrays.copyOf(r, i);
            }
            r[i] = it.next();
        }
        return it.hasNext() ? finishToArray(r, it) : r;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation returns an array containing all the elements
     * returned by this collection's iterator in the same order, stored in
     * consecutive elements of the array, starting with index {@code 0}.
     * If the number of elements returned by the iterator is too large to
     * fit into the specified array, then the elements are returned in a
     * newly allocated array with length equal to the number of elements
     * returned by the iterator, even if the size of this collection
     * changes during iteration, as might happen if the collection permits
     * concurrent modification during iteration.  The {@code size} method is
     * called only as an optimization hint; the correct result is returned
     * even if the iterator returns a different number of elements.
     *
     * <p>This method is equivalent to:
     *
     *  <pre> {@code
     * List<E> list = new ArrayList<E>(size());
     * for (E e : this)
     *     list.add(e);
     * return list.toArray(a);
     * }</pre>
     *
     * <p>
     * 返回一个包含此集合中所有元素的数组；返回数组的运行时类型是指定数组的类型。如果集合可以存放在指定数组中，则将其返回在其中。否则，将分配一个具有指定数组运行时类型且大小为此集合大小的新数组
     * </p>
     * <p>
     * 如果此集合适合指定的数组并且有多余空间（即数组中的元素多于此集合），则集合结束后数组中紧接的元素将被设置为 null。（仅当调用者知道此集合不包含任何 null 元素时，这在确定此集合的长度时才有用。）
     * </p>
     * <p>
     * 如果这个集合对其元素通过迭代器返回的顺序作出任何保证，则此方法必须以相同的顺序返回这些元素。
     * </p>
     * <p>
     * 像 toArray() 方法一样，此方法充当基于数组的 API 与基于集合的 API 之间的桥梁。此外，此方法允许精确控制输出数组的运行时类型，并且在某些情况下，可用于节省分配成本。
     * </p>
     * <p>
     * 这个实现返回一个数组，该数组包含由此集合的迭代器返回的所有元素，顺序相同，存储在数组的连续元素中，从索引 0 开始。
     * 如果迭代器返回的元素数量过多，无法放入指定的数组中，则这些元素将被返回到一个新分配的数组中，该数组的长度等于迭代器返回的元素数量，即使在迭代期间此集合的大小发生变化，例如如果集合在迭代期间允许并发修改时可能发生的情况。
     * size 方法仅作为优化提示调用；即使迭代器返回不同数量的元素，也会返回正确的结果
     * </p>
     *
     * @throws ArrayStoreException  {@inheritDoc}
     * @throws NullPointerException {@inheritDoc}
     */
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        // Estimate size of array; be prepared to see more or fewer elements
        int size = size();
        // 如果数组a比当前集合的size大,那么当前集合中的元素就会放到数组a中; 如果数组a比当期那集合size小,那么就会新创建一个数组,传进来的数组a只是用来确定类型
        T[] r = a.length >= size ? a : (T[])java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), size);
        Iterator<E> it = iterator();

        /**
         *
         * 会进入 if (! it.hasNext()) 判断里面取的, 有两种可能:
         *  1) 传进来的数组a比当前集合的元素多, 比如 a.length = 100, size() = 3
         *     那么上面代码就会将a赋值给r(T[] r = a), 进入下面for循环的时候, i 需要到100, 而 it 只执行3次, 所以会进入 if (! it.hasNext) 判断
         *  2) 在进行下面代码的过程中, 当前集合对象中的元素被删除了, 那么也会进入 if (! it.hasNext()) 判断
         *      注: 在ArrayList的iterator实现中,如果在iterator遍历的过程中对原始集合进行了修改, ArrayList会抛出 ConcurrentModificationException
         *          但是其它的实现说不定不会抛出异常
         *
         * 会进入 finishToArray(r,it) 方法里的, 有可能是在执行下面代码的过程中, 当前集合对象中添加了元素
         *
         */
        for (int i = 0; i < r.length; i++) {
            if (! it.hasNext()) { // fewer elements than expected
                if (a == r) {
                    // 数组比集合元素多时，紧跟末尾之后设 null 的契约
                    r[i] = null; // null-terminate
                } else if (a.length < i) {
                    // 进入到了这里, 说明上面的 if (a == r) 没有满足, 也说明 r 是新建的数组
                    // 但 a 甚至比实际元素还短
                    return Arrays.copyOf(r, i);
                } else {
                    // 进入到了这里, 说明上面的 if (a == r) 没有满足, 也说明 r 是新建的数组
                    // 进入到了这里, 说明上面的 else if (a.length < i) 没有满足, 说明 a 足够容纳 i 个元素
                    // 总结: r 是新建的数组, a 足够容纳 i 个元素
                    System.arraycopy(r, 0, a, 0, i);
                    if (a.length > i) {
                        a[i] = null;
                    }
                }
                return a;
            }
            r[i] = (T)it.next();
        }
        // more elements than expected
        return it.hasNext() ? finishToArray(r, it) : r;
    }

    /**
     * The maximum size of array to allocate.
     * Some VMs reserve some header words in an array.
     * Attempts to allocate larger arrays may result in
     * OutOfMemoryError: Requested array size exceeds VM limit
     *
     * 要分配的数组最大大小。一些虚拟机会在数组中保留一些头部字。尝试分配更大的数组可能会导致 OutOfMemoryError：请求的数组大小超出虚拟机限制
     *
     */
    private static final int MAX_ARRAY_SIZE = Integer.MAX_VALUE - 8;

    /**
     * Reallocates the array being used within toArray when the iterator
     * returned more elements than expected, and finishes filling it from
     * the iterator.
     *
     * 当迭代器返回的元素比预期更多时，重新分配 toArray 中使用的数组，并从迭代器完成填充它。
     *
     * @param r the array, replete with previously stored elements 这个数组，保存了之前存储的元素
     * @param it the in-progress iterator over this collection 对该集合的正在进行的迭代器
     * @return array containing the elements in the given array, plus any
     *         further elements returned by the iterator, trimmed to size
     */
    @SuppressWarnings("unchecked")
    private static <T> T[] finishToArray(T[] r, Iterator<?> it) {
        int i = r.length;   // 从数组末尾开始
        while (it.hasNext()) {
            int cap = r.length; // 当前容量
            if (i == cap) { // 数组已满,需要扩容
                int newCap = cap + (cap >> 1) + 1;
                // overflow-conscious code
                if (newCap - MAX_ARRAY_SIZE > 0)
                    newCap = hugeCapacity(cap + 1);
                r = Arrays.copyOf(r, newCap);
            }
            r[i++] = (T)it.next();
        }
        // trim if overallocated
        return (i == r.length) ? r : Arrays.copyOf(r, i);
    }

    private static int hugeCapacity(int minCapacity) {
        if (minCapacity < 0) // overflow
            throw new OutOfMemoryError("Required array size too large");
        return (minCapacity > MAX_ARRAY_SIZE) ? Integer.MAX_VALUE : MAX_ARRAY_SIZE;
    }

    // Modification Operations

    /**
     * {@inheritDoc}
     *
     * <p>This implementation always throws an UnsupportedOperationException</p>
     *
     * <p>
     * 确保此集合包含指定的元素（可选操作）。如果此集合因调用而发生变化，则返回 true。（如果此集合不允许重复并且已包含指定元素，则返回 false。）
     * </p>
     * <p>
     * 支持此操作的集合可能会对可以添加到该集合的元素施加限制。特别是，一些集合将拒绝添加 null 元素，而其他集合则会对可以添加的元素类型施加限制。集合类应在其文档中清楚地说明对可以添加的元素的任何限制。
     * </p>
     * <p>
     * 如果集合因任何原因拒绝添加特定元素，而不是因为它已经包含该元素，它必须抛出异常（而不是返回 false）。这保持了一个不变量，即在此调用返回后，集合总是包含指定的元素。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IllegalStateException         {@inheritDoc}
     */
    public boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over the collection looking for the
     * specified element.  If it finds the element, it removes the element
     * from the collection using the iterator's remove method.
     *
     * <p>Note that this implementation throws an
     * <tt>UnsupportedOperationException</tt> if the iterator returned by this
     * collection's iterator method does not implement the <tt>remove</tt>
     * method and this collection contains the specified object.
     *
     * <p>
     * 如果存在（可选操作），从此集合中删除指定元素的单个实例。更正式地说，如果此集合包含一个或多个这样的元素，则删除一个元素 e，使得 (o==null ? e==null : o.equals(e))。如果此集合包含指定元素（或等价地，如果此集合因调用而发生更改），则返回 true。
     * </p>
     * <p>
     * 此实现遍历集合以查找指定元素。如果找到该元素，它会使用迭代器的 remove 方法从集合中移除该元素。
     * </p>
     * <p>
     * 请注意，如果此集合的迭代器方法返回的迭代器不实现 remove 方法，并且该集合包含指定的对象，则此实现会抛出 UnsupportedOperationException
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     */
    public boolean remove(Object o) {
        Iterator<E> it = iterator();
        if (o==null) {
            while (it.hasNext()) {
                if (it.next()==null) {
                    it.remove();
                    return true;
                }
            }
        } else {
            while (it.hasNext()) {
                if (o.equals(it.next())) {
                    it.remove();
                    return true;
                }
            }
        }
        return false;
    }


    // Bulk Operations

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over the specified collection,
     * checking each element returned by the iterator in turn to see
     * if it's contained in this collection.  If all elements are so
     * contained <tt>true</tt> is returned, otherwise <tt>false</tt>.
     *
     * <p>
     * 如果此集合包含指定集合中的所有元素，则返回真
     * </p>
     * <p>
     * 此实现遍历指定的集合，依次检查迭代器返回的每个元素，以查看它是否包含在此集合中。如果所有元素都包含在其中，则返回 true，否则返回 false。
     * </p>
     *
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @see #contains(Object)
     */
    public boolean containsAll(Collection<?> c) {
        for (Object e : c)
            if (!contains(e))
                return false;
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over the specified collection, and adds
     * each object returned by the iterator to this collection, in turn.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> unless <tt>add</tt> is
     * overridden (assuming the specified collection is non-empty).
     *
     * <p>
     * 将指定集合中的所有元素添加到此集合中（可选操作）。如果在操作进行期间修改了指定集合，则此操作的行为未定义。（这意味着如果指定的集合是此集合且此集合非空，则此调用的行为未定义。）
     * </p>
     * <p>
     * 此实现遍历指定的集合，并将迭代器返回的每个对象依次添加到该集合中
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IllegalStateException         {@inheritDoc}
     *
     * @see #add(Object)
     */
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            if (add(e)) {
                modified = true;
            }
        }
        return modified;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over this collection, checking each
     * element returned by the iterator in turn to see if it's contained
     * in the specified collection.  If it's so contained, it's removed from
     * this collection with the iterator's <tt>remove</tt> method.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the iterator returned by the
     * <tt>iterator</tt> method does not implement the <tt>remove</tt> method
     * and this collection contains one or more elements in common with the
     * specified collection.
     *
     * <p>
     * 移除此集合中所有也包含在指定集合中的元素（可选操作）。此调用返回后，此集合将不包含与指定集合共有的任何元素
     * </p>
     * <p>
     * 此实现遍历此集合，依次检查迭代器返回的每个元素，以查看它是否包含在指定的集合中。如果包含，则使用迭代器的 remove 方法将其从此集合中移除
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     *
     * @see #remove(Object)
     * @see #contains(Object)
     */
    public boolean removeAll(Collection<?> c) {
        Objects.requireNonNull(c);
        boolean modified = false;
        Iterator<?> it = iterator();
        while (it.hasNext()) {
            if (c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over this collection, checking each
     * element returned by the iterator in turn to see if it's contained
     * in the specified collection.  If it's not so contained, it's removed
     * from this collection with the iterator's <tt>remove</tt> method.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the iterator returned by the
     * <tt>iterator</tt> method does not implement the <tt>remove</tt> method
     * and this collection contains one or more elements not present in the
     * specified collection.
     *
     * <p>
     * 仅保留此集合中包含在指定集合中的元素（可选操作）。换句话说，移除此集合中所有不包含在指定集合中的元素。
     * </p>
     * <p>
     * 此实现遍历此集合，依次检查迭代器返回的每个元素，以查看它是否包含在指定的集合中。如果不包含，则使用迭代器的 remove 方法将其从此集合中移除
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     *
     * @see #remove(Object)
     * @see #contains(Object)
     */
    public boolean retainAll(Collection<?> c) {
        Objects.requireNonNull(c);
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation iterates over this collection, removing each
     * element using the <tt>Iterator.remove</tt> operation.  Most
     * implementations will probably choose to override this method for
     * efficiency.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the iterator returned by this
     * collection's <tt>iterator</tt> method does not implement the
     * <tt>remove</tt> method and this collection is non-empty.
     *
     * <p>
     * 从此集合中移除所有元素（可选操作）。此方法返回后，集合将为空
     * </p>
     * <p>
     * 此实现遍历此集合，使用 Iterator.remove 操作移除每个元素。大多数实现可能会选择覆盖此方法以提高效率。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     */
    public void clear() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }


    //  String conversion

    /**
     * Returns a string representation of this collection.  The string
     * representation consists of a list of the collection's elements in the
     * order they are returned by its iterator, enclosed in square brackets
     * (<tt>"[]"</tt>).  Adjacent elements are separated by the characters
     * <tt>", "</tt> (comma and space).  Elements are converted to strings as
     * by {@link String#valueOf(Object)}.
     *
     * @return a string representation of this collection
     */
    public String toString() {
        Iterator<E> it = iterator();
        if (! it.hasNext())
            return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (;;) {
            E e = it.next();
            sb.append(e == this ? "(this Collection)" : e);
            if (! it.hasNext())
                return sb.append(']').toString();
            sb.append(',').append(' ');
        }
    }

}
