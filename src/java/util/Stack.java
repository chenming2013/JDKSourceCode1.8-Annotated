/*
 * Copyright (c) 1994, 2010, Oracle and/or its affiliates. All rights reserved.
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
 * The <code>Stack</code> class represents a last-in-first-out
 * (LIFO) stack of objects. It extends class <tt>Vector</tt> with five
 * operations that allow a vector to be treated as a stack. The usual
 * <tt>push</tt> and <tt>pop</tt> operations are provided, as well as a
 * method to <tt>peek</tt> at the top item on the stack, a method to test
 * for whether the stack is <tt>empty</tt>, and a method to <tt>search</tt>
 * the stack for an item and discover how far it is from the top.
 * <p>
 * When a stack is first created, it contains no items.
 *
 * <p>A more complete and consistent set of LIFO stack operations is
 * provided by the {@link Deque} interface and its implementations, which
 * should be used in preference to this class.  For example:
 * <pre>   {@code
 *   Deque<Integer> stack = new ArrayDeque<Integer>();}</pre>
 *
 * <p>
 * Stack 类表示一个后进先出（LIFO）的对象栈。它通过五个操作扩展了 Vector 类，使Vector可以当作栈来使用。它提供了常用的 push 和 pop 操作，还提供了查看栈顶项的方法、测试栈是否为空的方法，以及在栈中搜索某项并查明其距栈顶多远的方法。
 * </p>
 * <p>
 * 栈刚创建时，其中不包含任何项
 * </p>
 * <p>
 * Deque 接口及其实现提供了更完整、更一致的 LIFO 栈操作，应优先使用它们而不是本类。例如：
 *  Deque<Integer> stack = new ArrayDeque<Integer>();
 * </p>
 * <p>
 * 个人认为JDK中Stack类处理的不是很好, 因为Stack继承了Vector, 就会有许多Vector类的方法, 但这些方法对于栈的概念来说不合适
 * 如果要服用之前的代码, 比较好的方式应该是委派
 * </p>
 *
 * @author  Jonathan Payne
 * @since   JDK1.0
 */
public
class Stack<E> extends Vector<E> {
    /**
     * Creates an empty Stack.
     */
    public Stack() {
    }

    /**
     * Pushes an item onto the top of this stack. This has exactly
     * the same effect as:
     * <blockquote><pre>
     * addElement(item)</pre></blockquote>
     *
     * 将一项压入此栈的顶部。这与以下操作的效果完全相同:
     *      addElement(item)
     *
     * @param   item   the item to be pushed onto this stack.
     * @return  the <code>item</code> argument.
     * @see     java.util.Vector#addElement
     */
    public E push(E item) {
        addElement(item);

        return item;
    }

    /**
     * Removes the object at the top of this stack and returns that
     * object as the value of this function.
     *
     * 移除该栈顶部的对象，并将该对象作为此函数的返回值返回
     *
     * @return  The object at the top of this stack (the last item
     *          of the <tt>Vector</tt> object).
     * @throws  EmptyStackException  if this stack is empty.
     */
    public synchronized E pop() {
        E       obj;
        int     len = size();

        obj = peek();
        removeElementAt(len - 1);

        return obj;
    }

    /**
     * Looks at the object at the top of this stack without removing it
     * from the stack.
     *
     * 查看此栈顶部的对象，但不将其从栈中移除
     *
     * @return  the object at the top of this stack (the last item
     *          of the <tt>Vector</tt> object).
     * @throws  EmptyStackException  if this stack is empty.
     */
    public synchronized E peek() {
        int     len = size();

        if (len == 0)
            throw new EmptyStackException();
        return elementAt(len - 1);
    }

    /**
     * Tests if this stack is empty.
     *
     * 判断栈是否为空
     *
     * @return  <code>true</code> if and only if this stack contains
     *          no items; <code>false</code> otherwise.
     */
    public boolean empty() {
        return size() == 0;
    }

    /**
     * Returns the 1-based position where an object is on this stack.
     * If the object <tt>o</tt> occurs as an item in this stack, this
     * method returns the distance from the top of the stack of the
     * occurrence nearest the top of the stack; the topmost item on the
     * stack is considered to be at distance <tt>1</tt>. The <tt>equals</tt>
     * method is used to compare <tt>o</tt> to the
     * items in this stack.
     *
     * 返回对象在此栈中从 1 开始计数的位置。如果对象 o 作为一项出现在此栈中，该方法返回距栈顶最近的那次出现距栈顶的距离；栈中最顶部的项被视为距离 1。比较 o 与此栈中的项时使用 equals 方法
     *
     * 查找一个对象举例栈顶元素的距离:
     *  1) 如果指定对象不能在栈中找到, 返回-1
     *  2) 如果指定对象能在栈中找到, 返回的就是距栈顶元素的距离
     *      举个例子: 如果栈中有5个元素(索引最大为4), 指定查找的对象o在index为3的位置找到,那么调用此方法返回的就是2; 如果指定对象o在index为4的位置找到, 调用此方法返回的就是1;
     *      这个距离可以理解为: 从栈顶数到找到的那个元素数了多少个(从1开始数), 比如指定查找的对象o在index为3的位置找到时, 从栈顶(index=4)开始数,数了两个,所以返回的就是2
     * @param   o   the desired object.
     * @return  the 1-based position from the top of the stack where
     *          the object is located; the return value <code>-1</code>
     *          indicates that the object is not on the stack.
     */
    public synchronized int search(Object o) {
        int i = lastIndexOf(o);

        if (i >= 0) {
            return size() - i;
        }
        return -1;
    }

    /** use serialVersionUID from JDK 1.0.2 for interoperability */
    private static final long serialVersionUID = 1224463164541339165L;
}
