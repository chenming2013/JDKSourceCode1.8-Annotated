/*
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

/*
 *
 *
 *
 *
 *
 * Written by Doug Lea with assistance from members of JCP JSR-166
 * Expert Group and released to the public domain, as explained at
 * http://creativecommons.org/publicdomain/zero/1.0/
 */

package java.util;

/**
 * A collection designed for holding elements prior to processing.
 * Besides basic {@link java.util.Collection Collection} operations,
 * queues provide additional insertion, extraction, and inspection
 * operations.  Each of these methods exists in two forms: one throws
 * an exception if the operation fails, the other returns a special
 * value (either {@code null} or {@code false}, depending on the
 * operation).  The latter form of the insert operation is designed
 * specifically for use with capacity-restricted {@code Queue}
 * implementations; in most implementations, insert operations cannot
 * fail.
 *
 * <table BORDER CELLPADDING=3 CELLSPACING=1>
 * <caption>Summary of Queue methods</caption>
 *  <tr>
 *    <td></td>
 *    <td ALIGN=CENTER><em>Throws exception</em></td>
 *    <td ALIGN=CENTER><em>Returns special value</em></td>
 *  </tr>
 *  <tr>
 *    <td><b>Insert</b></td>
 *    <td>{@link Queue#add add(e)}</td>
 *    <td>{@link Queue#offer offer(e)}</td>
 *  </tr>
 *  <tr>
 *    <td><b>Remove</b></td>
 *    <td>{@link Queue#remove remove()}</td>
 *    <td>{@link Queue#poll poll()}</td>
 *  </tr>
 *  <tr>
 *    <td><b>Examine</b></td>
 *    <td>{@link Queue#element element()}</td>
 *    <td>{@link Queue#peek peek()}</td>
 *  </tr>
 * </table>
 *
 * <p>Queues typically, but do not necessarily, order elements in a
 * FIFO (first-in-first-out) manner.  Among the exceptions are
 * priority queues, which order elements according to a supplied
 * comparator, or the elements' natural ordering, and LIFO queues (or
 * stacks) which order the elements LIFO (last-in-first-out).
 * Whatever the ordering used, the <em>head</em> of the queue is that
 * element which would be removed by a call to {@link #remove() } or
 * {@link #poll()}.  In a FIFO queue, all new elements are inserted at
 * the <em>tail</em> of the queue. Other kinds of queues may use
 * different placement rules.  Every {@code Queue} implementation
 * must specify its ordering properties.
 *
 * <p>The {@link #offer offer} method inserts an element if possible,
 * otherwise returning {@code false}.  This differs from the {@link
 * java.util.Collection#add Collection.add} method, which can fail to
 * add an element only by throwing an unchecked exception.  The
 * {@code offer} method is designed for use when failure is a normal,
 * rather than exceptional occurrence, for example, in fixed-capacity
 * (or &quot;bounded&quot;) queues.
 *
 * <p>The {@link #remove()} and {@link #poll()} methods remove and
 * return the head of the queue.
 * Exactly which element is removed from the queue is a
 * function of the queue's ordering policy, which differs from
 * implementation to implementation. The {@code remove()} and
 * {@code poll()} methods differ only in their behavior when the
 * queue is empty: the {@code remove()} method throws an exception,
 * while the {@code poll()} method returns {@code null}.
 *
 * <p>The {@link #element()} and {@link #peek()} methods return, but do
 * not remove, the head of the queue.
 *
 * <p>The {@code Queue} interface does not define the <i>blocking queue
 * methods</i>, which are common in concurrent programming.  These methods,
 * which wait for elements to appear or for space to become available, are
 * defined in the {@link java.util.concurrent.BlockingQueue} interface, which
 * extends this interface.
 *
 * <p>{@code Queue} implementations generally do not allow insertion
 * of {@code null} elements, although some implementations, such as
 * {@link LinkedList}, do not prohibit insertion of {@code null}.
 * Even in the implementations that permit it, {@code null} should
 * not be inserted into a {@code Queue}, as {@code null} is also
 * used as a special return value by the {@code poll} method to
 * indicate that the queue contains no elements.
 *
 * <p>{@code Queue} implementations generally do not define
 * element-based versions of methods {@code equals} and
 * {@code hashCode} but instead inherit the identity based versions
 * from class {@code Object}, because element-based equality is not
 * always well-defined for queues with the same elements but different
 * ordering properties.
 *
 *
 * <p>This interface is a member of the
 * <a href="{@docRoot}/../technotes/guides/collections/index.html">
 * Java Collections Framework</a>.
 *
 * <p>
 * 一种专为 "在处理元素之前保存元素" 而设计的集合。除了基本的 Collection 操作之外，队列还提供了额外的插入(入队)、提取(出队)与检查(查看队首元素)操作。
 * 这些方法中的每一种都有两种形式：一种在操作失败时抛出异常，另一种返回一个特殊值（根据操作的不同，可能是 null 或 false）。
 * 后一种插入操作形式是专门为有容量限制的队列实现而设计的，在大多数实现中，插入操作不会失败。
 *              Throws exception        Returns special value
 * Insert       add(e)                  offer(e)
 * Remove       remove()                poll()
 * Examin       element()               peek()
 * </p>
 * <p>
 * 队列通常，但不一定，会以先进先出（FIFO）的方式排列元素。例外情况包括优先队列，它根据提供的比较器或元素的自然顺序对元素进行排序，以及后进先出（LIFO）队列（或栈），它们按后进先出顺序对元素进行排序。
 * 无论使用何种排序，队列的头部元素是通过调用 remove() 或 poll() 会被移除的那个元素.在 FIFO 队列中，所有新元素都插入到队列的尾部。其他类型的队列可能使用不同的放置规则。每个队列实现都必须指定其排序属性.
 * </p>
 * <p>
 * offer 方法在可能的情况下插入一个元素，否则返回 false。这不同于 Collection.add 方法，后者只有通过抛出未检查的异常才可能添加元素失败。
 * remove() 和 poll() 方法的区别仅在于队列为空时的行为：remove() 方法会抛出异常，而 poll() 方法则返回 null.
 * </p>
 * <p>
 * element() 和 peek() 方法返回队列的头部元素，但不删除它
 * </p>
 * <p>
 * Queue 接口没有定义阻塞队列方法，这些方法在并发编程中很常见。这些方法会等待元素(说明队列为空)出现或等待空间可用(说明队列已满)，它们定义在 java.util.concurrent.BlockingQueue 接口中，该接口继承自此接口。
 * </p>
 * <p>
 * 队列的实现通常不允许插入空元素，尽管一些实现（如 LinkedList）不禁止插入空值。即使在允许插入的实现中，也不应将空值插入队列，因为空值也被 poll 方法用作特殊的返回值，以表示队列中没有元素（如果返回了null, 那究竟是没有这个元素, 还是这个元素就是null呢？这时就无法区分了）。
 * </p>
 * <p>
 * 队列实现通常不定义基于元素的 equals 和 hashCode 方法版本，而是继承自 Object 类的基于身份(内存地址)的版本，因为对于 "具有相同元素但不同排序属性" 的队列，基于元素的相等性并不总是定义良好的
 * </p>
 *
 * @see java.util.Collection
 * @see LinkedList
 * @see PriorityQueue
 * @see java.util.concurrent.LinkedBlockingQueue
 * @see java.util.concurrent.BlockingQueue
 * @see java.util.concurrent.ArrayBlockingQueue
 * @see java.util.concurrent.LinkedBlockingQueue
 * @see java.util.concurrent.PriorityBlockingQueue
 * @since 1.5
 * @author Doug Lea
 * @param <E> the type of elements held in this collection
 */
public interface Queue<E> extends Collection<E> {
    /**
     * Inserts the specified element into this queue if it is possible to do so
     * immediately without violating capacity restrictions, returning
     * {@code true} upon success and throwing an {@code IllegalStateException}
     * if no space is currently available.
     *
     * <p>
     * 如果可以立即插入而不违反容量限制，则将指定元素插入此队列，成功时返回 true，如果当前没有可用空间，则抛出 IllegalStateException
     * </p>
     *
     * @param e the element to add
     * @return {@code true} (as specified by {@link Collection#add})
     * @throws IllegalStateException if the element cannot be added at this
     *         time due to capacity restrictions
     * @throws ClassCastException if the class of the specified element
     *         prevents it from being added to this queue
     * @throws NullPointerException if the specified element is null and
     *         this queue does not permit null elements
     * @throws IllegalArgumentException if some property of this element
     *         prevents it from being added to this queue
     */
    boolean add(E e);

    /**
     * Inserts the specified element into this queue if it is possible to do
     * so immediately without violating capacity restrictions.
     * When using a capacity-restricted queue, this method is generally
     * preferable to {@link #add}, which can fail to insert an element only
     * by throwing an exception.
     *
     * <p>
     * 如果可以立即插入而不违反容量限制，则将指定的元素插入此队列。在使用容量受限的队列时，这种方法通常比 add 更可取，add 只有在抛出异常时才会无法插入元素。
     * </p>
     *
     * @param e the element to add
     * @return {@code true} if the element was added to this queue, else
     *         {@code false}
     * @throws ClassCastException if the class of the specified element
     *         prevents it from being added to this queue
     * @throws NullPointerException if the specified element is null and
     *         this queue does not permit null elements
     * @throws IllegalArgumentException if some property of this element
     *         prevents it from being added to this queue
     */
    boolean offer(E e);

    /**
     * Retrieves and removes the head of this queue.  This method differs
     * from {@link #poll poll} only in that it throws an exception if this
     * queue is empty.
     *
     * 检索并移除此队列的头部。此方法与 poll 的区别仅在于，如果此队列为空，它会抛出异常
     *
     * @return the head of this queue
     * @throws NoSuchElementException if this queue is empty
     */
    E remove();

    /**
     * Retrieves and removes the head of this queue, or returns {@code null} if this queue is empty.
     *
     * 检索并移除此队列的头部，如果此队列为空，则返回 null。
     *
     * @return the head of this queue, or {@code null} if this queue is empty
     */
    E poll();

    /**
     * Retrieves, but does not remove, the head of this queue.  This method
     * differs from {@link #peek peek} only in that it throws an exception
     * if this queue is empty.
     *
     * 检索但不移除此队列的头部。此方法与 peek 的区别在于，如果此队列为空，它会抛出异常。
     *
     * @return the head of this queue
     * @throws NoSuchElementException if this queue is empty
     */
    E element();

    /**
     * Retrieves, but does not remove, the head of this queue, or returns {@code null} if this queue is empty.
     *
     * 检索但不移除此队列的头部，如果此队列为空，则返回 null。
     *
     * @return the head of this queue, or {@code null} if this queue is empty
     */
    E peek();
}
