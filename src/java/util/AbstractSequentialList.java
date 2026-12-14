/*
 * Copyright (c) 1997, 2006, Oracle and/or its affiliates. All rights reserved.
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
 * This class provides a skeletal implementation of the <tt>List</tt>
 * interface to minimize the effort required to implement this interface
 * backed by a "sequential access" data store (such as a linked list).  For
 * random access data (such as an array), <tt>AbstractList</tt> should be used
 * in preference to this class.<p>
 *
 * This class is the opposite of the <tt>AbstractList</tt> class in the sense
 * that it implements the "random access" methods (<tt>get(int index)</tt>,
 * <tt>set(int index, E element)</tt>, <tt>add(int index, E element)</tt> and
 * <tt>remove(int index)</tt>) on top of the list's list iterator, instead of the other way around.<p>
 *
 * To implement a list the programmer needs only to extend this class and
 * provide implementations for the <tt>listIterator</tt> and <tt>size</tt>
 * methods.  For an unmodifiable list, the programmer need only implement the
 * list iterator's <tt>hasNext</tt>, <tt>next</tt>, <tt>hasPrevious</tt>,
 * <tt>previous</tt> and <tt>index</tt> methods.<p>
 *
 * For a modifiable list the programmer should additionally implement the list
 * iterator's <tt>set</tt> method.  For a variable-size list the programmer
 * should additionally implement the list iterator's <tt>remove</tt> and <tt>add</tt> methods.<p>
 *
 * The programmer should generally provide a void (no argument) and collection
 * constructor, as per the recommendation in the <tt>Collection</tt> interface specification.<p>
 *
 * This class is a member of the <a href="{@docRoot}/../technotes/guides/collections/index.html"> Java Collections Framework</a>.
 *
 * <p>
 * 这个类提供了 List 接口的骨架实现，以最小化实现由“顺序访问”数据存储（例如链表）支持的该接口所需的工作量。对于随机访问数据（例如数组），应该优先使用 AbstractList 而不是这个类。
 * </p>
 * <p>
 * 这个类与 AbstractList 类正好相反，因为它在列表的列表迭代器之上实现了“随机访问”方法（get(int index)、set(int index, E element)、add(int index, E element) 和 remove(int index)），而不是反过来
 * 这句话是什么意思呢？
 * 解释: AbstractList中定义好了iterator的实现,但是get()方法确实抽象的,需要子类去实现,也就是说get()方法是基础的方法,iterator方法是上层使用的方法, 我们可以在AbstractList的源码中看到 iterator() 的 next() 中使用到了 get(), 这就要求子类去实现 get() 方法。
 *      而AbstractSequentialList中定义好了get()方法的实现,但是iterator()方法却是抽象的,需要子类去实现,也就是说iterator()方法是基础的方法,get()方法是上层使用的方法, 我们可以在AbstractSequentialList的源码中看到 get() 的实现中使用到了 listIterator(), 这就要求子类去实现 listIterator() 方法。
 *      为什么要这样设计呢?
 *      是因为不同数据结构的天然特性不同:
 *          数据结构	            天然擅长的操作	            应该继承
 *          数组（ArrayList）	get(index) → O(1)	        AbstractList
 *          链表（LinkedList）	顺序遍历/迭代器 → O(1) 步进	AbstractSequentialList
 *      总结: AbstractList 让子类实现 get(index)，框架据此构建迭代器；AbstractSequentialList 反过来，让子类实现 listIterator()，框架据此构建 get/set/add/remove。两者互为镜像，分别适配"随机访问型"和"顺序访问型"数据结构。
 * </p>
 * <p>
 * 要实现一个列表，程序员只需要扩展此类并提供 listIterator 和 size 方法的实现。对于不可修改的列表，程序员只需要实现列表迭代器的 hasNext、next、hasPrevious、previous 和 index 方法。
 * </p>
 * <p>
 * 对于可修改列表，程序员还应实现列表迭代器的 set 方法。对于可变大小的列表，程序员还应实现列表迭代器的 remove 和 add 方法。
 * </p>
 * <p>
 * 根据集合接口规范的建议，程序员通常应提供一个 void（无参数）构造函数和一个集合构造函数。
 * </p>
 *
 * @author  Josh Bloch
 * @author  Neal Gafter
 * @see Collection
 * @see List
 * @see AbstractList
 * @see AbstractCollection
 * @since 1.2
 */

public abstract class AbstractSequentialList<E> extends AbstractList<E> {
    /**
     * Sole constructor.  (For invocation by subclass constructors, typically implicit.)
     */
    protected AbstractSequentialList() {
    }

    /**
     * Returns the element at the specified position in this list.
     *
     * <p>This implementation first gets a list iterator pointing to the
     * indexed element (with <tt>listIterator(index)</tt>).  Then, it gets
     * the element using <tt>ListIterator.next</tt> and returns it.
     *
     * <p>
     * 返回此列表中指定位置的元素
     * </p>
     * <p>
     * 这个实现首先获取一个指向索引元素的列表迭代器（使用 listIterator(index)）。然后，它使用 ListIterator 的 next 获取该元素并返回。
     * </p>
     *
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public E get(int index) {
        try {
            return listIterator(index).next();
        } catch (NoSuchElementException exc) {
            throw new IndexOutOfBoundsException("Index: "+index);
        }
    }

    /**
     * Replaces the element at the specified position in this list with the
     * specified element (optional operation).
     *
     * <p>This implementation first gets a list iterator pointing to the
     * indexed element (with <tt>listIterator(index)</tt>).  Then, it gets
     * the current element using <tt>ListIterator.next</tt> and replaces it
     * with <tt>ListIterator.set</tt>.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the list iterator does not
     * implement the <tt>set</tt> operation.
     *
     * <p>
     * 用指定的元素替换此列表中指定位置的元素（可选操作）
     * </p>
     * <p>
     * 该实现首先获取指向索引元素的列表迭代器（使用 listIterator(index)）。然后，它使用 ListIterator.next 获取当前元素并使用 ListIterator.set 进行替换。
     * </p>
     * <p>
     * 请注意，如果列表迭代器未实现 set 操作，则此实现将抛出 UnsupportedOperationException
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public E set(int index, E element) {
        try {
            ListIterator<E> e = listIterator(index);
            E oldVal = e.next();
            e.set(element);
            return oldVal;
        } catch (NoSuchElementException exc) {
            throw new IndexOutOfBoundsException("Index: "+index);
        }
    }

    /**
     * Inserts the specified element at the specified position in this list
     * (optional operation).  Shifts the element currently at that position
     * (if any) and any subsequent elements to the right (adds one to their
     * indices).
     *
     * <p>This implementation first gets a list iterator pointing to the
     * indexed element (with <tt>listIterator(index)</tt>).  Then, it
     * inserts the specified element with <tt>ListIterator.add</tt>.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the list iterator does not
     * implement the <tt>add</tt> operation.
     *
     * <p>
     * 在此列表中的指定位置插入指定元素（可选操作）。将当前位置的元素（如果有）及其后续的元素向右移动（其索引值加一）。
     * </p>
     * <p>
     * 该实现首先获取一个指向索引元素的列表迭代器（使用 listIterator(index)）。然后，它使用 ListIterator.add 插入指定的元素。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public void add(int index, E element) {
        try {
            listIterator(index).add(element);
        } catch (NoSuchElementException exc) {
            throw new IndexOutOfBoundsException("Index: "+index);
        }
    }

    /**
     * Removes the element at the specified position in this list (optional
     * operation).  Shifts any subsequent elements to the left (subtracts one
     * from their indices).  Returns the element that was removed from the
     * list.
     *
     * <p>This implementation first gets a list iterator pointing to the
     * indexed element (with <tt>listIterator(index)</tt>).  Then, it removes
     * the element with <tt>ListIterator.remove</tt>.
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the list iterator does not
     * implement the <tt>remove</tt> operation.
     *
     * <p>
     * 移除此列表中指定位置的元素（可选操作）。将任何后续元素向左移动（其索引减一）。返回从列表中移除的元素。
     * </p>
     * <p>
     * 该实现首先获取一个指向索引元素的列表迭代器（使用 listIterator(index)）。然后，它使用 ListIterator.remove 删除该元素。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public E remove(int index) {
        try {
            ListIterator<E> e = listIterator(index);
            E outCast = e.next();
            e.remove();
            return outCast;
        } catch (NoSuchElementException exc) {
            throw new IndexOutOfBoundsException("Index: "+index);
        }
    }


    // Bulk Operations

    /**
     * Inserts all of the elements in the specified collection into this
     * list at the specified position (optional operation).  Shifts the
     * element currently at that position (if any) and any subsequent
     * elements to the right (increases their indices).  The new elements
     * will appear in this list in the order that they are returned by the
     * specified collection's iterator.  The behavior of this operation is
     * undefined if the specified collection is modified while the
     * operation is in progress.  (Note that this will occur if the specified
     * collection is this list, and it's nonempty.)
     *
     * <p>This implementation gets an iterator over the specified collection and
     * a list iterator over this list pointing to the indexed element (with
     * <tt>listIterator(index)</tt>).  Then, it iterates over the specified
     * collection, inserting the elements obtained from the iterator into this
     * list, one at a time, using <tt>ListIterator.add</tt> followed by
     * <tt>ListIterator.next</tt> (to skip over the added element).
     *
     * <p>Note that this implementation will throw an
     * <tt>UnsupportedOperationException</tt> if the list iterator returned by
     * the <tt>listIterator</tt> method does not implement the <tt>add</tt>
     * operation.
     *
     * <p>
     * 将指定集合中的所有元素插入到该列表的指定位置（可选操作）。将当前位置（如果有）及其后续的元素向右移动（增加它们的索引）。新元素将在此列表中按指定集合的迭代器返回的顺序出现。如果在操作进行时修改了指定集合，则该操作的行为未定义。（请注意，如果指定集合是此列表且非空，则会发生这种情况。）
     * </p>
     * <p>
     * 此实现获取指定集合的迭代器以及指向带索引元素的此列表的列表迭代器（使用 listIterator(index)）。然后，它遍历指定集合，将从迭代器获得的元素逐一插入到该列表中，使用 ListIterator.add，然后使用 ListIterator.next（跳过已添加的元素）。
     * </p>
     *
     * @throws UnsupportedOperationException {@inheritDoc}
     * @throws ClassCastException            {@inheritDoc}
     * @throws NullPointerException          {@inheritDoc}
     * @throws IllegalArgumentException      {@inheritDoc}
     * @throws IndexOutOfBoundsException     {@inheritDoc}
     */
    public boolean addAll(int index, Collection<? extends E> c) {
        try {
            boolean modified = false;
            ListIterator<E> e1 = listIterator(index);
            Iterator<? extends E> e2 = c.iterator();
            while (e2.hasNext()) {
                e1.add(e2.next());
                modified = true;
            }
            return modified;
        } catch (NoSuchElementException exc) {
            throw new IndexOutOfBoundsException("Index: "+index);
        }
    }


    // Iterators

    /**
     * Returns an iterator over the elements in this list (in proper
     * sequence).<p>
     *
     * This implementation merely returns a list iterator over the list.
     *
     * <p>
     * 返回该列表中元素的迭代器（按正确的顺序）。
     * </p>
     * <p>
     * 此实现仅返回列表的列表迭代器
     * </p>
     *
     * @return an iterator over the elements in this list (in proper sequence)
     */
    public Iterator<E> iterator() {
        return listIterator();
    }

    /**
     * Returns a list iterator over the elements in this list (in proper
     * sequence).
     *
     * 返回此列表中元素的列表迭代器（按正确顺序）。
     *
     * @param  index index of first element to be returned from the list
     *         iterator (by a call to the <code>next</code> method) 从列表迭代器返回的第一个元素的索引（通过调用 next 方法）
     * @return a list iterator over the elements in this list (in proper
     *         sequence)
     * @throws IndexOutOfBoundsException {@inheritDoc}
     */
    public abstract ListIterator<E> listIterator(int index);
}
