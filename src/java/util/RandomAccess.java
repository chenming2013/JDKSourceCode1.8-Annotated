/*
 * Copyright (c) 2000, 2006, Oracle and/or its affiliates. All rights reserved.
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
 * Marker interface used by <tt>List</tt> implementations to indicate that
 * they support fast (generally constant time) random access.  The primary
 * purpose of this interface is to allow generic algorithms to alter their
 * behavior to provide good performance when applied to either random or
 * sequential access lists.
 *
 * <p>The best algorithms for manipulating random access lists (such as
 * <tt>ArrayList</tt>) can produce quadratic behavior when applied to
 * sequential access lists (such as <tt>LinkedList</tt>).  Generic list
 * algorithms are encouraged to check whether the given list is an
 * <tt>instanceof</tt> this interface before applying an algorithm that would
 * provide poor performance if it were applied to a sequential access list,
 * and to alter their behavior if necessary to guarantee acceptable
 * performance.
 *
 * <p>It is recognized that the distinction between random and sequential
 * access is often fuzzy.  For example, some <tt>List</tt> implementations
 * provide asymptotically linear access times if they get huge, but constant
 * access times in practice.  Such a <tt>List</tt> implementation
 * should generally implement this interface.  As a rule of thumb, a
 * <tt>List</tt> implementation should implement this interface if,
 * for typical instances of the class, this loop:
 * <pre>
 *     for (int i=0, n=list.size(); i &lt; n; i++)
 *         list.get(i);
 * </pre>
 * runs faster than this loop:
 * <pre>
 *     for (Iterator i=list.iterator(); i.hasNext(); )
 *         i.next();
 * </pre>
 *
 * <p>This interface is a member of the <a href="{@docRoot}/../technotes/guides/collections/index.html"> Java Collections Framework</a>.
 *
 * <p>
 * 标记接口，由 List 实现使用，用于指示它们支持快速（一般为常数时间）随机访问。该接口的主要目的是允许通用算法改变其行为，以在应用于随机或顺序访问列表时提供良好的性能。
 * </p>
 * <p>
 * 用于操作随机访问列表（如 ArrayList）的最佳算法在应用于顺序访问列表（如 LinkedList）时可能会产生二次行为。鼓励通用列表算法在应用可能导致顺序访问列表性能较差的算法之前，检查给定列表是否是该接口的实例，并在必要时改变其行为以保证可接受的性能。
 * </p>
 * <p>
 * 人们认识到，随机访问和顺序访问之间的区别通常是模糊的。例如，如果某些 List 实现变得非常大，它们可能提供渐近线性的访问时间，但在实际中访问时间是常数。这样的 List 实现通常应该实现此接口。根据经验法则，如果对于该类的典型实例，这个循环:
 * for (int i=0, n=list. size(); i < n; i++)
 *           list. get(i);
 * 比下面的循环运行的更快:
 * for (Iterator i=list. iterator(); i. hasNext(); )
 *           i. next();
 * 那么 List 实现应该实现此接口。
 * </p>
 *
 * @since 1.4
 */
public interface RandomAccess {
}
