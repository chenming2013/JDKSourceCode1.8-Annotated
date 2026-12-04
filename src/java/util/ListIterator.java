/*
 * Copyright (c) 1997, 2011, Oracle and/or its affiliates. All rights reserved.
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
 * An iterator for lists that allows the programmer
 * to traverse the list in either direction, modify
 * the list during iteration, and obtain the iterator's
 * current position in the list. A {@code ListIterator}
 * has no current element; its <I>cursor position</I> always
 * lies between the element that would be returned by a call
 * to {@code previous()} and the element that would be
 * returned by a call to {@code next()}.
 * An iterator for a list of length {@code n} has {@code n+1} possible
 * cursor positions, as illustrated by the carets ({@code ^}) below:
 * <PRE>
 *                      Element(0)   Element(1)   Element(2)   ... Element(n-1)
 * cursor positions:  ^            ^            ^            ^                  ^
 * </PRE>
 * Note that the {@link #remove} and {@link #set(Object)} methods are
 * <i>not</i> defined in terms of the cursor position;  they are defined to
 * operate on the last element returned by a call to {@link #next} or
 * {@link #previous()}.
 *
 * <p>This interface is a member of the
 * <a href="{@docRoot}/../technotes/guides/collections/index.html">
 * Java Collections Framework</a>.
 *
 * <p>
 * 用于列表的迭代器，允许程序员在任意方向遍历列表，在迭代过程中修改列表，并获取迭代器在列表中的当前位置。ListIterator 没有当前元素；它的光标位置总是位于调用 previous() 返回的元素与调用 next() 返回的元素之间。
 * 长度为 n 的列表的迭代器有 n+1 个可能的光标位置，如下方的插入符号 (^) 所示：
 * </p>
 * <p>
 * 注意，remove 和 set(Object) 方法不是根据光标位置定义的；它们是被定义为在对 next 或 previous() 的调用返回的最后一个元素上操作。
 * </p>
 * <p>
 * 先理解光标: 光标不是指向某个元素，而是位于两个元素之间。长度为 n 的列表有 n + 1 个光标位置
 *       索引:        0       1       2
 *       列表:       [A]     [B]     [C]
 *   光标位置:     ^       ^       ^       ^
 *     位置值:     0       1       2       3
 * 光标位于位置 k 时：
 *      • nextIndex() 返回 k，也就是下一次 next() 将返回元素的索引。
 *      • previousIndex() 返回 k - 1，也就是下一次 previous() 将返回元素的索引。
 * </p>
 * <p>
 * 我翻译成一下大概意思,listIterator的cursor指针指向的不是下标的位置,和传统意义上有些不一样,
 * ListIterator每次调用previous()或者next()方法都是跨过一个元素,并且返回的也正是这个跨过的元素
 * 如果这时候调用了remove()或者set(),操作的其实是返回的那个位置的对象
 * </p>
 *
 * <p>
 * 使用时记住:
 *  1. 光标位于元素之间, next() 和 previous() 才会移动它。
 *  2. remove() 和 set() 操作的是最近一次返回的元素。
 *  3. add() 在光标处插入，并使新元素位于光标左侧。
 *  4. 修改方法是可选操作；若具体迭代器不支持，会抛出 UnsupportedOperationException。
 *  5. 遍历期间应使用迭代器自身的修改方法，避免通过其他方式修改列表导致迭代行为异常。
 * </p>
 *
 * @author  Josh Bloch
 * @see Collection
 * @see List
 * @see Iterator
 * @see Enumeration
 * @see List#listIterator()
 * @since   1.2
 */
public interface ListIterator<E> extends Iterator<E> {
    // Query Operations

    /**
     * Returns {@code true} if this list iterator has more elements when
     * traversing the list in the forward direction. (In other words,
     * returns {@code true} if {@link #next} would return an element rather
     * than throwing an exception.)
     *
     * <p>
     * 如果此列表迭代器在按正向遍历列表时有更多元素，则返回 true。（换句话说，如果 next 返回一个元素而不是抛出异常，则返回 true。）
     * </p>
     *
     * @return {@code true} if the list iterator has more elements when
     *         traversing the list in the forward direction
     */
    boolean hasNext();

    /**
     * Returns the next element in the list and advances the cursor position.
     * This method may be called repeatedly to iterate through the list,
     * or intermixed with calls to {@link #previous} to go back and forth.
     * (Note that alternating calls to {@code next} and {@code previous}
     * will return the same element repeatedly.)
     *
     * <p>
     * 返回列表中的下一个元素并移动光标位置。此方法可以重复调用以遍历列表，或者与调用 previous 混合使用以来回移动。（请注意，交替调用 next 和 previous 会重复返回相同的元素。）
     * </p>
     * @return the next element in the list
     * @throws NoSuchElementException if the iteration has no next element
     */
    E next();

    /**
     * Returns {@code true} if this list iterator has more elements when
     * traversing the list in the reverse direction.  (In other words,
     * returns {@code true} if {@link #previous} would return an element
     * rather than throwing an exception.)
     *
     * <p>
     *     如果在反向遍历列表时此列表迭代器有更多元素，则返回 true。（换句话说，如果 previous 会返回一个元素而不是抛出异常，则返回 true。）
     * </p>
     * @return {@code true} if the list iterator has more elements when
     *         traversing the list in the reverse direction
     */
    boolean hasPrevious();

    /**
     * Returns the previous element in the list and moves the cursor
     * position backwards.  This method may be called repeatedly to
     * iterate through the list backwards, or intermixed with calls to
     * {@link #next} to go back and forth.  (Note that alternating calls
     * to {@code next} and {@code previous} will return the same
     * element repeatedly.)
     *
     * <p>
     * 返回列表中的上一个元素并将光标位置向后移动。此方法可以重复调用以反向遍历列表，或者与调用 next 交替使用来前后移动。（注意，交替调用 next 和 previous 会重复返回相同的元素。）
     * </p>
     *
     * @return the previous element in the list
     * @throws NoSuchElementException if the iteration has no previous
     *         element
     */
    E previous();

    /**
     * Returns the index of the element that would be returned by a
     * subsequent call to {@link #next}. (Returns list size if the list
     * iterator is at the end of the list.)
     *
     * <p>
     * 返回随后调用 next 时将被返回的元素的索引。（如果列表迭代器位于列表末尾，则返回列表大小。）
     * </p>
     *
     * @return the index of the element that would be returned by a
     *         subsequent call to {@code next}, or list size if the list
     *         iterator is at the end of the list
     */
    int nextIndex();

    /**
     * Returns the index of the element that would be returned by a
     * subsequent call to {@link #previous}. (Returns -1 if the list
     * iterator is at the beginning of the list.)
     *
     * <p>
     * 返回随后调用 previous 时会返回的元素的索引。（如果列表迭代器位于列表开头，则返回 -1。）
     * </p>
     *
     * @return the index of the element that would be returned by a
     *         subsequent call to {@code previous}, or -1 if the list
     *         iterator is at the beginning of the list
     */
    int previousIndex();


    // Modification Operations

    /**
     * Removes from the list the last element that was returned by {@link
     * #next} or {@link #previous} (optional operation).  This call can
     * only be made once per call to {@code next} or {@code previous}.
     * It can be made only if {@link #add} has not been
     * called after the last call to {@code next} or {@code previous}.
     *
     * <p>
     * 从列表中移除上一次由 next 或 previous 返回的最后一个元素（可选操作）。每次调用 next 或 previous 只可调用一次此方法。只有在上一次调用 next 或 previous 之后未调用 add 时才能调用此方法。
     * </p>
     *
     * @throws UnsupportedOperationException if the {@code remove}
     *         operation is not supported by this list iterator
     * @throws IllegalStateException if neither {@code next} nor
     *         {@code previous} have been called, or {@code remove} or
     *         {@code add} have been called after the last call to
     *         {@code next} or {@code previous}
     */
    void remove();

    /**
     * Replaces the last element returned by {@link #next} or
     * {@link #previous} with the specified element (optional operation).
     * This call can be made only if neither {@link #remove} nor {@link
     * #add} have been called after the last call to {@code next} or
     * {@code previous}.
     *
     * <p>
     * 用指定的元素替换由 next 或 previous 返回的最后一个元素（可选操作）。只有在上一次调用 next 或 previous 之后未调用 remove 或 add 的情况下，才能进行此调用。
     * </p>
     *
     * @param e the element with which to replace the last element returned by
     *          {@code next} or {@code previous}
     * @throws UnsupportedOperationException if the {@code set} operation
     *         is not supported by this list iterator
     * @throws ClassCastException if the class of the specified element
     *         prevents it from being added to this list
     * @throws IllegalArgumentException if some aspect of the specified
     *         element prevents it from being added to this list
     * @throws IllegalStateException if neither {@code next} nor
     *         {@code previous} have been called, or {@code remove} or
     *         {@code add} have been called after the last call to
     *         {@code next} or {@code previous}
     */
    void set(E e);

    /**
     * Inserts the specified element into the list (optional operation).
     * The element is inserted immediately before the element that
     * would be returned by {@link #next}, if any, and after the element
     * that would be returned by {@link #previous}, if any.  (If the
     * list contains no elements, the new element becomes the sole element
     * on the list.)  The new element is inserted before the implicit
     * cursor: a subsequent call to {@code next} would be unaffected, and a
     * subsequent call to {@code previous} would return the new element.
     * (This call increases by one the value that would be returned by a
     * call to {@code nextIndex} or {@code previousIndex}.)
     *
     * <p>
     * 将指定的元素插入列表中（可选操作）。该元素会立即插入在 next 方法将返回的元素之前（如果存在的话），并且在 previous 方法将返回的元素之后（如果存在的话）。如果列表中没有元素，则新元素将成为列表中唯一的元素。新元素会插入在隐式光标之前：随后的 next 调用不会受到影响，随后的 previous 调用将返回新元素。此调用会使 nextIndex 或 previousIndex 调用返回的值增加一。
     * </p>
     *
     * @param e the element to insert
     * @throws UnsupportedOperationException if the {@code add} method is
     *         not supported by this list iterator
     * @throws ClassCastException if the class of the specified element
     *         prevents it from being added to this list
     * @throws IllegalArgumentException if some aspect of this element
     *         prevents it from being added to this list
     */
    void add(E e);
}
