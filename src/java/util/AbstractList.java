/*
 * Copyright (c) 1997, 2012, Oracle and/or its affiliates. All rights reserved.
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
 * This class provides a skeletal implementation of the {@link List}
 * interface to minimize the effort required to implement this interface
 * backed by a "random access" data store (such as an array).  For sequential
 * access data (such as a linked list), {@link AbstractSequentialList} should
 * be used in preference to this class.
 *
 * <p>To implement an unmodifiable list, the programmer needs only to extend
 * this class and provide implementations for the {@link #get(int)} and
 * {@link List#size() size()} methods.
 *
 * <p>To implement a modifiable list, the programmer must additionally
 * override the {@link #set(int, Object) set(int, E)} method (which otherwise
 * throws an {@code UnsupportedOperationException}).  If the list is
 * variable-size the programmer must additionally override the
 * {@link #add(int, Object) add(int, E)} and {@link #remove(int)} methods.
 *
 * <p>The programmer should generally provide a void (no argument) and collection
 * constructor, as per the recommendation in the {@link Collection} interface
 * specification.
 *
 * <p>Unlike the other abstract collection implementations, the programmer does
 * <i>not</i> have to provide an iterator implementation; the iterator and
 * list iterator are implemented by this class, on top of the "random access"
 * methods:
 * {@link #get(int)},
 * {@link #set(int, Object) set(int, E)},
 * {@link #add(int, Object) add(int, E)} and
 * {@link #remove(int)}.
 *
 * <p>The documentation for each non-abstract method in this class describes its
 * implementation in detail.  Each of these methods may be overridden if the
 * collection being implemented admits a more efficient implementation.
 *
 * <p>This class is a member of the
 * <a href="{@docRoot}/../technotes/guides/collections/index.html">
 * Java Collections Framework</a>.
 *
 * <p>
 * 这个类提供了 List 接口的骨架实现，以最小化实现由“随机访问”数据存储（例如数组）支持的此接口所需的工作量。对于顺序访问数据（例如链表），应优先使用 AbstractSequentialList(LinkedList继承了AbstractSequentialList)，而不是这个类。
 * </p>
 * <p>
 * 要实现一个不可修改的列表，程序员只需要扩展这个类并提供 get(int) 和 size() 方法的实现
 * </p>
 * <p>
 * 要实现一个可修改的列表，程序员还必须重写 set(int, E) 方法（否则该方法会抛出 UnsupportedOperationException）。如果列表是可变长度的，程序员还必须重写 add(int, E) 和 remove(int) 方法。
 * </p>
 * <p>
 * 要实现一个可修改的列表，程序员还必须重写 set(int, E) 方法（否则该方法会抛出 UnsupportedOperationException）。如果列表是可变长度的，程序员还必须重写 add(int, E) 和 remove(int) 方法。
 * </p>
 * <p>
 * 根据 Collection 接口规范的建议，程序员通常应提供一个 void（无参数）构造函数和一个集合构造函数。
 * </p>
 * <p>
 * 与其他抽象集合实现不同，程序员不需要提供迭代器实现；迭代器和列表迭代器由该类实现，基于“随机访问”方法：get(int)、set(int, E)、add(int, E) 和 remove(int)
 * </p>
 * <p>
 * 该类中每个非抽象方法的文档都详细描述了其实现。 如果所实现的集合允许更高效的实现，则可以重写这些方法中的每一个。
 * </p>
 * @author  Josh Bloch
 * @author  Neal Gafter
 * @since 1.2
 */

public abstract class AbstractList<E> extends AbstractCollection<E> implements List<E> {
    /**
     * Sole constructor.  (For invocation by subclass constructors, typically implicit.)
     * 唯一构造函数。（由子类构造函数调用，通常是隐式的。）
     */
    protected AbstractList() {
    }

    /**
     * Appends the specified element to the end of this list (optional operation).
     *
     * <p>Lists that support this operation may place limitations on what
     * elements may be added to this list.  In particular, some
     * lists will refuse to add null elements, and others will impose
     * restrictions on the type of elements that may be added.  List
     * classes should clearly specify in their documentation any restrictions
     * on what elements may be added.
     *
     * <p>This implementation calls {@code add(size(), e)}.
     *
     * <p>Note that this implementation throws an
     * {@code UnsupportedOperationException} unless
     * {@link #add(int, Object) add(int, E)} is overridden.
     *
     * <p>
     * 将指定的元素追加到此列表的末尾（可选操作）。
     * </p>
     * <p>
     * 支持此操作的列表可能会对可以添加到该列表中的元素设置限制。
     * 特别是，一些列表会拒绝添加空元素，而其他列表会对可以添加的元素类型施加限制。
     * 列表类应在其文档中清楚地说明可以添加哪些元素的任何限制。
     * </p>
     * <p>
     * 此实现调用 add(size(), e)。
     * </p>
     * <p>
     * 请注意，除非重写 add(int, E)，否则此实现会抛出 UnsupportedOperationException。
     * </p>
     *
     * @param e element to be appended to this list
     * @return {@code true} (as specified by {@link Collection#add})
     * @throws UnsupportedOperationException if the {@code add} operation
     *         is not supported by this list
     * @throws ClassCastException if the class of the specified element
     *         prevents it from being added to this list
     * @throws NullPointerException if the specified element is null and this
     *         list does not permit null elements
     * @throws IllegalArgumentException if some property of this element
     *         prevents it from being added to this list
     */
    public boolean add(E e) {
        add(size(), e);
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * 返回此列表中指定位置的元素
     *
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    abstract public E get(int index);

    /**
     * {@inheritDoc}
     *
     * <p>This implementation always throws an {@code UnsupportedOperationException}.
     *
     * <p>
     * 用指定的元素替换此列表中指定位置的元素（可选操作）
     * </p>
     * <p>
     * 这个实现总是抛出 UnsupportedOperationException
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public E set(int index, E element) {
        throw new UnsupportedOperationException();
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation always throws an {@code UnsupportedOperationException}.
     *
     * <p>
     * 在此列表中的指定位置插入指定元素（可选操作）。将当前位置的元素（如果有）及其后续的元素向右移动（它们的索引加一）。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public void add(int index, E element) {
        throw new UnsupportedOperationException();
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation always throws an {@code UnsupportedOperationException}.
     *
     * <p>
     * 移除此列表中指定位置的元素（可选操作）。将任何后续元素向左移动（其索引减一）。返回从列表中移除的元素
     * </p>
     * <p>
     * 此实现总是抛出 UnsupportedOperationException
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public E remove(int index) {
        throw new UnsupportedOperationException();
    }


    // Search Operations

    /**
     * {@inheritDoc}
     *
     * <p>This implementation first gets a list iterator (with
     * {@code listIterator()}).  Then, it iterates over the list until the
     * specified element is found or the end of the list is reached.
     *
     * <p>
     * 返回此列表中指定元素首次出现的索引，如果此列表不包含该元素，则返回 -1。更正式地说，返回最低索引 i，使得 (o==null ? get(i)==null : o.equals(get(i)))，如果不存在这样的索引，则返回 -1.
     * </p>
     * <p>
     * 此实现首先获取一个列表迭代器（使用 listIterator()）。然后，它遍历列表，直到找到指定元素或到达列表末尾。
     * </p>
     *
     * @throws ClassCastException   {@inheritDoc}
     * @throws NullPointerException {@inheritDoc}
     */
    public int indexOf(Object o) {
        ListIterator<E> it = listIterator();
        if (o==null) {
            while (it.hasNext())
                if (it.next()==null)
                    return it.previousIndex();
        } else {
            while (it.hasNext())
                if (o.equals(it.next()))
                    return it.previousIndex();
        }
        return -1;
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation first gets a list iterator that points to the end
     * of the list (with {@code listIterator(size())}).  Then, it iterates
     * backwards over the list until the specified element is found, or the
     * beginning of the list is reached.
     *
     * <p>
     * 返回此列表中指定元素最后一次出现的索引，如果此列表不包含该元素则返回 -1。更正式地说，返回最大的索引 i，使得 (o==null ? get(i)==null : o.equals(get(i)))，如果没有这样的索引，则返回 -1。
     * </p>
     * <p>
     * 这个实现首先获取一个指向列表末尾的列表迭代器（使用 listIterator(size())）。然后，它向列表的反方向迭代，直到找到指定元素或到达列表开头。
     * </p>
     *
     * @throws ClassCastException   {@inheritDoc}
     * @throws NullPointerException {@inheritDoc}
     */
    public int lastIndexOf(Object o) {
        ListIterator<E> it = listIterator(size());
        if (o==null) {
            while (it.hasPrevious())
                if (it.previous()==null)
                    return it.nextIndex();
        } else {
            while (it.hasPrevious())
                if (o.equals(it.previous()))
                    return it.nextIndex();
        }
        return -1;
    }


    // Bulk Operations

    /**
     * Removes all of the elements from this list (optional operation).
     * The list will be empty after this call returns.
     *
     * <p>This implementation calls {@code removeRange(0, size())}.
     *
     * <p>Note that this implementation throws an
     * {@code UnsupportedOperationException} unless {@code remove(int
     * index)} or {@code removeRange(int fromIndex, int toIndex)} is
     * overridden.
     *
     * <p>
     * 从此列表中移除所有元素（可选操作）。在此调用返回后，列表将为空。
     * </p>
     * <p>
     * 此实现调用 removeRange(0, size())。
     * </p>
     * <p>
     * 请注意，除非重写了 remove(int index) 或 removeRange(int fromIndex, int toIndex)，否则此实现会抛出 UnsupportedOperationException
     * </p>
     *
     * @throws UnsupportedOperationException if the {@code clear} operation
     *         is not supported by this list
     */
    public void clear() {
        removeRange(0, size());
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation gets an iterator over the specified collection
     * and iterates over it, inserting the elements obtained from the
     * iterator into this list at the appropriate position, one at a time,
     * using {@code add(int, E)}.
     * Many implementations will override this method for efficiency.
     *
     * <p>Note that this implementation throws an
     * {@code UnsupportedOperationException} unless
     * {@link #add(int, Object) add(int, E)} is overridden.
     *
     * <p>
     * 将指定集合中的所有元素插入到该列表的指定位置（可选操作）。将当前位置的元素（如果有）及其后续元素向右移动（增加它们的索引）。新元素将在此列表中以指定集合的迭代器返回的顺序出现。
     * 如果在操作进行时修改了指定的集合，则该操作的行为是未定义的。（请注意，如果指定的集合是此列表且非空，则会发生这种情况。）
     * </p>
     * <p>
     * 此实现获取指定集合的迭代器并对其进行迭代，将从迭代器获得的元素逐一插入到该列表的适当位置，使用 add(int, E)。许多实现会为了效率而重写此方法。
     * </p>
     * <p>
     * 请注意，除非重写 add(int, E)，否则此实现会抛出 UnsupportedOperationException。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public boolean addAll(int index, Collection<? extends E> c) {
        rangeCheckForAdd(index);
        boolean modified = false;
        // 这种遍历的方法效率很低,最主要的消耗是在遍历里面进行的add操作,每一次add操作都可能发生数组的扩容以及数组复制操作,所以效率很低
        // 所以子类ArrayList重写了addAll方法
        for (E e : c) {
            add(index++, e);
            modified = true;
        }
        return modified;
    }


    // Iterators

    /**
     * Returns an iterator over the elements in this list in proper sequence.
     *
     * <p>This implementation returns a straightforward implementation of the
     * iterator interface, relying on the backing list's {@code size()},
     * {@code get(int)}, and {@code remove(int)} methods.
     *
     * <p>Note that the iterator returned by this method will throw an
     * {@link UnsupportedOperationException} in response to its
     * {@code remove} method unless the list's {@code remove(int)} method is
     * overridden.
     *
     * <p>This implementation can be made to throw runtime exceptions in the
     * face of concurrent modification, as described in the specification
     * for the (protected) {@link #modCount} field.
     *
     * <p>
     * 返回该列表中元素的迭代器，按正确的顺序。
     * </p>
     * <p>
     * 此实现返回一个直接的迭代器接口实现，依赖于备份列表的 size()、get(int) 和 remove(int) 方法。
     * </p>
     * <p>
     * 请注意，除非重写了列表的 remove(int) 方法，否则此方法返回的迭代器在调用其 remove 方法时会抛出 UnsupportedOperationException。
     * </p>
     * <p>
     * 正如(modCount)字段的规范中所描述的，这种实现可能在面对并发修改时抛出运行时异常。
     * </p>
     *
     * @return an iterator over the elements in this list in proper sequence
     */
    public Iterator<E> iterator() {
        return new Itr();
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation returns {@code listIterator(0)}.
     *
     * <p>
     * 返回此列表中元素的列表迭代器（按正确顺序）。
     * </p>
     * <p>
     * 此实现返回 listIterator(0)。
     * </p>
     *
     * @see #listIterator(int)
     */
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation returns a straightforward implementation of the
     * {@code ListIterator} interface that extends the implementation of the
     * {@code Iterator} interface returned by the {@code iterator()} method.
     * The {@code ListIterator} implementation relies on the backing list's
     * {@code get(int)}, {@code set(int, E)}, {@code add(int, E)}
     * and {@code remove(int)} methods.
     *
     * <p>Note that the list iterator returned by this implementation will
     * throw an {@link UnsupportedOperationException} in response to its
     * {@code remove}, {@code set} and {@code add} methods unless the
     * list's {@code remove(int)}, {@code set(int, E)}, and
     * {@code add(int, E)} methods are overridden.
     *
     * <p>This implementation can be made to throw runtime exceptions in the
     * face of concurrent modification, as described in the specification for
     * the (protected) {@link #modCount} field.
     *
     * <p>
     * 返回此列表中元素的列表迭代器（按正确顺序），从列表中指定的位置开始。指定的索引表示初始调用 next 时返回的第一个元素。初始调用 previous 将返回索引减一的元素。
     * </p>
     * <p>
     * 该实现返回了 ListIterator 接口的一个直接实现，该实现扩展了由 iterator() 方法返回的 Iterator 接口的实现。ListIterator 实现依赖于支持列表的 get(int)、set(int, E)、add(int, E) 和 remove(int) 方法
     * </p>
     * <p>
     * 请注意，这种实现返回的列表迭代器在调用其 remove、set 和 add 方法时会抛出 UnsupportedOperationException，除非列表的 remove(int)、set(int, E) 和 add(int, E) 方法被重写。
     * </p>
     * <p>
     * 正如（受保护的）规范中所描述的，这个实现可能在面对并发修改时抛出运行时异常。
     * </p>
     *
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public ListIterator<E> listIterator(final int index) {
        rangeCheckForAdd(index);

        return new ListItr(index);
    }

    private class Itr implements Iterator<E> {
        /**
         * Index of element to be returned by subsequent call to next.
         *
         * 将由后续对 next 的调用返回的元素索引。
         */
        int cursor = 0;

        /**
         * Index of element returned by most recent call to next or previous.
         * Reset to -1 if this element is deleted by a call to remove.
         *
         * 由最近一次调用 next 或 previous 返回的元素的索引。
         * 如果该元素被 remove 调用删除，则重置为 -1。
         *
         */
        int lastRet = -1;

        /**
         * The modCount value that the iterator believes that the backing List should have.
         * If this expectation is violated, the iterator has detected concurrent modification.
         *
         * 迭代器认为支持的列表应该具有的 modCount 值。如果这一期望被违反，迭代器就检测到了并发修改
         */
        int expectedModCount = modCount;

        public boolean hasNext() {
            return cursor != size();
        }

        public E next() {
            checkForComodification();
            try {
                int i = cursor;
                E next = get(i);
                lastRet = i;
                cursor = i + 1;
                return next;
            } catch (IndexOutOfBoundsException e) {
                checkForComodification();
                throw new NoSuchElementException();
            }
        }

        public void remove() {
            if (lastRet < 0)
                throw new IllegalStateException();
            checkForComodification();

            try {
                AbstractList.this.remove(lastRet);
                if (lastRet < cursor)
                    cursor--;
                lastRet = -1;
                expectedModCount = modCount;
            } catch (IndexOutOfBoundsException e) {
                throw new ConcurrentModificationException();
            }
        }

        final void checkForComodification() {
            if (modCount != expectedModCount)
                throw new ConcurrentModificationException();
        }
    }

    private class ListItr extends Itr implements ListIterator<E> {
        ListItr(int index) {
            cursor = index;
        }

        public boolean hasPrevious() {
            return cursor != 0;
        }

        public E previous() {
            checkForComodification();
            try {
                int i = cursor - 1;
                E previous = get(i);
                lastRet = cursor = i;
                return previous;
            } catch (IndexOutOfBoundsException e) {
                checkForComodification();
                throw new NoSuchElementException();
            }
        }

        public int nextIndex() {
            return cursor;
        }

        public int previousIndex() {
            return cursor-1;
        }

        public void set(E e) {
            if (lastRet < 0)
                throw new IllegalStateException();
            checkForComodification();

            try {
                AbstractList.this.set(lastRet, e);
                expectedModCount = modCount;
            } catch (IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }

        public void add(E e) {
            checkForComodification();

            try {
                int i = cursor;
                AbstractList.this.add(i, e);
                lastRet = -1;
                cursor = i + 1;
                expectedModCount = modCount;
            } catch (IndexOutOfBoundsException ex) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /**
     * {@inheritDoc}
     *
     * <p>This implementation returns a list that subclasses
     * {@code AbstractList}.  The subclass stores, in private fields, the
     * offset of the subList within the backing list, the size of the subList
     * (which can change over its lifetime), and the expected
     * {@code modCount} value of the backing list.  There are two variants
     * of the subclass, one of which implements {@code RandomAccess}.
     * If this list implements {@code RandomAccess} the returned list will
     * be an instance of the subclass that implements {@code RandomAccess}.
     *
     * <p>The subclass's {@code set(int, E)}, {@code get(int)},
     * {@code add(int, E)}, {@code remove(int)}, {@code addAll(int,
     * Collection)} and {@code removeRange(int, int)} methods all
     * delegate to the corresponding methods on the backing abstract list,
     * after bounds-checking the index and adjusting for the offset.  The
     * {@code addAll(Collection c)} method merely returns {@code addAll(size,
     * c)}.
     *
     * <p>The {@code listIterator(int)} method returns a "wrapper object"
     * over a list iterator on the backing list, which is created with the
     * corresponding method on the backing list.  The {@code iterator} method
     * merely returns {@code listIterator()}, and the {@code size} method
     * merely returns the subclass's {@code size} field.
     *
     * <p>All methods first check to see if the actual {@code modCount} of
     * the backing list is equal to its expected value, and throw a
     * {@code ConcurrentModificationException} if it is not.
     *
     * <p>
     * 返回此列表中从指定的 fromIndex（包含）到 toIndex（不包含）之间部分的视图。（如果 fromIndex 和 toIndex 相等，则返回的列表为空。）返回的列表由此列表支持，因此返回列表中的非结构性更改会反映在此列表中，反之亦然。
     * 返回的列表支持该列表支持的所有可选列表操作.
     * </p>
     * <p>
     * 该方法消除了对显式范围操作（通常存在于数组中）的需求。任何期望列表的操作都可以通过传递 subList 视图而不是整个列表来用作范围操作。例如，以下习惯用法可以从列表中删除一段元素：
     * <pre>
     *      list.subList(from, to).clear();
     * </pre>
     * 这比使用 {@code removeRange} 方法更为清晰，因为它显示了要删除的元素范围。 (The {@code removeRange} method is defined to be protected, so it can be invoked only by the list's subclass.)
     * </p>
     * <p>
     * 类似的习语可以为 indexOf 和 lastIndexOf 构造，Collections 类中的所有算法都可以应用于 subList.
     * 如果支持列表（即此列表）以返回的列表之外的任何方式进行结构性修改，则此方法返回的列表的语义将变为未定义。（结构性修改是指改变此列表的大小，或以其他方式干扰它，使正在进行的迭代可能产生不正确的结果。）
     * </p>
     * <p>
     * 此实现返回一个继承自 AbstractList 的列表。该子类在私有字段中存储了子列表在支撑列表中的偏移量、子列表的大小（在其生命周期中可以变化）以及支撑列表的预期 modCount 值。子类有两个变体，其中一个实现了 RandomAccess。如果该列表实现了 RandomAccess，则返回的列表将是实现了 RandomAccess 的子类实例。
     * </p>
     * <p>
     * 子类的 set(int, E)、get(int)、add(int, E)、remove(int)、addAll(int, Collection) 和 removeRange(int, int) 方法在进行索引边界检查并调整偏移量后，都委托给支持的抽象列表上的对应方法。addAll(Collection c) 方法仅仅返回 addAll(size, c)。
     * </p>
     * <p>
     * listIterator(int) 方法返回一个列表迭代器的“包装对象”，该迭代器是在支持列表上创建的，对应方法在支持列表上创建。
     * 迭代器方法仅返回 listIterator()，而大小方法仅返回子类的 size 字段
     * </p>
     * <p>
     * 所有方法首先检查底层列表的实际 modCount 是否等于其预期值，如果不相等则抛出 ConcurrentModificationException。
     * </p>
     *
     * @throws IndexOutOfBoundsException if an endpoint index value is out of range
     *         {@code (fromIndex < 0 || toIndex > size)}
     * @throws IllegalArgumentException if the endpoint indices are out of order
     *         {@code (fromIndex > toIndex)}
     */
    public List<E> subList(int fromIndex, int toIndex) {
        return (this instanceof RandomAccess ?
                new RandomAccessSubList<>(this, fromIndex, toIndex) :
                new SubList<>(this, fromIndex, toIndex));
    }

    // Comparison and hashing

    /**
     * Compares the specified object with this list for equality.  Returns
     * {@code true} if and only if the specified object is also a list, both
     * lists have the same size, and all corresponding pairs of elements in
     * the two lists are <i>equal</i>.  (Two elements {@code e1} and
     * {@code e2} are <i>equal</i> if {@code (e1==null ? e2==null :
     * e1.equals(e2))}.)  In other words, two lists are defined to be
     * equal if they contain the same elements in the same order.<p>
     *
     * This implementation first checks if the specified object is this
     * list. If so, it returns {@code true}; if not, it checks if the
     * specified object is a list. If not, it returns {@code false}; if so,
     * it iterates over both lists, comparing corresponding pairs of elements.
     * If any comparison returns {@code false}, this method returns
     * {@code false}.  If either iterator runs out of elements before the
     * other it returns {@code false} (as the lists are of unequal length);
     * otherwise it returns {@code true} when the iterations complete.
     *
     * @param o the object to be compared for equality with this list
     * @return {@code true} if the specified object is equal to this list
     */
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof List))
            return false;

        ListIterator<E> e1 = listIterator();
        ListIterator<?> e2 = ((List<?>) o).listIterator();
        while (e1.hasNext() && e2.hasNext()) {
            E o1 = e1.next();
            Object o2 = e2.next();
            if (!(o1==null ? o2==null : o1.equals(o2)))
                return false;
        }
        return !(e1.hasNext() || e2.hasNext());
    }

    /**
     * Returns the hash code value for this list.
     *
     * <p>This implementation uses exactly the code that is used to define the
     * list hash function in the documentation for the {@link List#hashCode}
     * method.
     *
     * @return the hash code value for this list
     */
    public int hashCode() {
        int hashCode = 1;
        for (E e : this)
            hashCode = 31*hashCode + (e==null ? 0 : e.hashCode());
        return hashCode;
    }

    /**
     * Removes from this list all of the elements whose index is between
     * {@code fromIndex}, inclusive, and {@code toIndex}, exclusive.
     * Shifts any succeeding elements to the left (reduces their index).
     * This call shortens the list by {@code (toIndex - fromIndex)} elements.
     * (If {@code toIndex==fromIndex}, this operation has no effect.)
     *
     * <p>This method is called by the {@code clear} operation on this list
     * and its subLists.  Overriding this method to take advantage of
     * the internals of the list implementation can <i>substantially</i>
     * improve the performance of the {@code clear} operation on this list
     * and its subLists.
     *
     * <p>This implementation gets a list iterator positioned before
     * {@code fromIndex}, and repeatedly calls {@code ListIterator.next}
     * followed by {@code ListIterator.remove} until the entire range has
     * been removed.  <b>Note: if {@code ListIterator.remove} requires linear
     * time, this implementation requires quadratic time.</b>
     *
     * @param fromIndex index of first element to be removed
     * @param toIndex index after last element to be removed
     */
    protected void removeRange(int fromIndex, int toIndex) {
        ListIterator<E> it = listIterator(fromIndex);
        for (int i=0, n=toIndex-fromIndex; i<n; i++) {
            it.next();
            it.remove();
        }
    }

    /**
     * The number of times this list has been <i>structurally modified</i>.
     * Structural modifications are those that change the size of the
     * list, or otherwise perturb it in such a fashion that iterations in
     * progress may yield incorrect results.
     *
     * <p>This field is used by the iterator and list iterator implementation
     * returned by the {@code iterator} and {@code listIterator} methods.
     * If the value of this field changes unexpectedly, the iterator (or list
     * iterator) will throw a {@code ConcurrentModificationException} in
     * response to the {@code next}, {@code remove}, {@code previous},
     * {@code set} or {@code add} operations.  This provides
     * <i>fail-fast</i> behavior, rather than non-deterministic behavior in
     * the face of concurrent modification during iteration.
     *
     * <p><b>Use of this field by subclasses is optional.</b> If a subclass
     * wishes to provide fail-fast iterators (and list iterators), then it
     * merely has to increment this field in its {@code add(int, E)} and
     * {@code remove(int)} methods (and any other methods that it overrides
     * that result in structural modifications to the list).  A single call to
     * {@code add(int, E)} or {@code remove(int)} must add no more than
     * one to this field, or the iterators (and list iterators) will throw
     * bogus {@code ConcurrentModificationExceptions}.  If an implementation
     * does not wish to provide fail-fast iterators, this field may be
     * ignored.
     *
     *
     * <p>
     * 此列表已被结构性修改的次数。结构性修改是指那些改变列表大小的操作，或以其他方式扰动列表的操作，以致正在进行的迭代可能产生不正确的结果。
     * </p>
     * <p>
     * 该字段由由 iterator 和 listIterator 方法返回的迭代器和列表迭代器实现使用。如果该字段的值意外变化，迭代器（或列表迭代器）将在 next、remove、previous、set 或 add 操作时抛出 ConcurrentModificationException。这提供了快速失败的行为，而不是在迭代过程中遇到并发修改时产生非确定性行为。
     * </p>
     * <p>
     * 子类使用此字段是可选的。如果子类希望提供快速失败迭代器（以及列表迭代器），那么它只需在其 add(int, E) 和 remove(int) 方法（以及任何其他重写的方法，这些方法会导致列表的结构性修改）中增加此字段的值。对 add(int, E) 或 remove(int) 的单次调用最多只能将此字段增加1，否则迭代器（和列表迭代器）将抛出虚假的 ConcurrentModificationExceptions。
     * 如果实现不希望提供快速失败迭代器，则可以忽略此字段
     * </p>
     */
    protected transient int modCount = 0;

    private void rangeCheckForAdd(int index) {
        if (index < 0 || index > size())
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
    }

    private String outOfBoundsMsg(int index) {
        return "Index: "+index+", Size: "+size();
    }
}

class SubList<E> extends AbstractList<E> {
    private final AbstractList<E> l;
    private final int offset;
    private int size;

    SubList(AbstractList<E> list, int fromIndex, int toIndex) {
        if (fromIndex < 0)
            throw new IndexOutOfBoundsException("fromIndex = " + fromIndex);
        if (toIndex > list.size())
            throw new IndexOutOfBoundsException("toIndex = " + toIndex);
        if (fromIndex > toIndex)
            throw new IllegalArgumentException("fromIndex(" + fromIndex +
                                               ") > toIndex(" + toIndex + ")");
        l = list;
        offset = fromIndex;
        size = toIndex - fromIndex;
        this.modCount = l.modCount;
    }

    public E set(int index, E element) {
        rangeCheck(index);
        checkForComodification();
        return l.set(index+offset, element);
    }

    public E get(int index) {
        rangeCheck(index);
        checkForComodification();
        return l.get(index+offset);
    }

    public int size() {
        checkForComodification();
        return size;
    }

    public void add(int index, E element) {
        rangeCheckForAdd(index);
        checkForComodification();
        l.add(index+offset, element);
        this.modCount = l.modCount;
        size++;
    }

    public E remove(int index) {
        rangeCheck(index);
        checkForComodification();
        E result = l.remove(index+offset);
        this.modCount = l.modCount;
        size--;
        return result;
    }

    protected void removeRange(int fromIndex, int toIndex) {
        checkForComodification();
        l.removeRange(fromIndex+offset, toIndex+offset);
        this.modCount = l.modCount;
        size -= (toIndex-fromIndex);
    }

    public boolean addAll(Collection<? extends E> c) {
        return addAll(size, c);
    }

    public boolean addAll(int index, Collection<? extends E> c) {
        rangeCheckForAdd(index);
        int cSize = c.size();
        if (cSize==0)
            return false;

        checkForComodification();
        l.addAll(offset+index, c);
        this.modCount = l.modCount;
        size += cSize;
        return true;
    }

    public Iterator<E> iterator() {
        return listIterator();
    }

    public ListIterator<E> listIterator(final int index) {
        checkForComodification();
        rangeCheckForAdd(index);

        return new ListIterator<E>() {
            private final ListIterator<E> i = l.listIterator(index+offset);

            public boolean hasNext() {
                return nextIndex() < size;
            }

            public E next() {
                if (hasNext())
                    return i.next();
                else
                    throw new NoSuchElementException();
            }

            public boolean hasPrevious() {
                return previousIndex() >= 0;
            }

            public E previous() {
                if (hasPrevious())
                    return i.previous();
                else
                    throw new NoSuchElementException();
            }

            public int nextIndex() {
                return i.nextIndex() - offset;
            }

            public int previousIndex() {
                return i.previousIndex() - offset;
            }

            public void remove() {
                i.remove();
                SubList.this.modCount = l.modCount;
                size--;
            }

            public void set(E e) {
                i.set(e);
            }

            public void add(E e) {
                i.add(e);
                SubList.this.modCount = l.modCount;
                size++;
            }
        };
    }

    public List<E> subList(int fromIndex, int toIndex) {
        return new SubList<>(this, fromIndex, toIndex);
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
    }

    private void rangeCheckForAdd(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
    }

    private String outOfBoundsMsg(int index) {
        return "Index: "+index+", Size: "+size;
    }

    private void checkForComodification() {
        if (this.modCount != l.modCount)
            throw new ConcurrentModificationException();
    }
}

class RandomAccessSubList<E> extends SubList<E> implements RandomAccess {
    RandomAccessSubList(AbstractList<E> list, int fromIndex, int toIndex) {
        super(list, fromIndex, toIndex);
    }

    public List<E> subList(int fromIndex, int toIndex) {
        return new RandomAccessSubList<>(this, fromIndex, toIndex);
    }
}
