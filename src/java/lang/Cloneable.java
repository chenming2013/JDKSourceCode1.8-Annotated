/*
 * Copyright (c) 1995, 2004, Oracle and/or its affiliates. All rights reserved.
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

package java.lang;

/**
 * A class implements the <code>Cloneable</code> interface to
 * indicate to the {@link java.lang.Object#clone()} method that it
 * is legal for that method to make a
 * field-for-field copy of instances of that class.
 * <p>
 * Invoking Object's clone method on an instance that does not implement the
 * <code>Cloneable</code> interface results in the exception
 * <code>CloneNotSupportedException</code> being thrown.
 * <p>
 * By convention, classes that implement this interface should override
 * <tt>Object.clone</tt> (which is protected) with a public method.
 * See {@link java.lang.Object#clone()} for details on overriding this
 * method.
 * <p>
 * Note that this interface does <i>not</i> contain the <tt>clone</tt> method.
 * Therefore, it is not possible to clone an object merely by virtue of the
 * fact that it implements this interface.  Even if the clone method is invoked
 * reflectively, there is no guarantee that it will succeed.
 *
 * <p>
 * 一个类实现 Cloneable 接口是为了向 Object.clone() 方法表明，该方法可以合法地对该类的实例进行字段逐一复制。
 * </p>
 * <p>
 * 在未实现 Cloneable 接口的实例上调用对象的 clone 方法会导致抛出 CloneNotSupportedException 异常
 * </p>
 * <p>
 * 按照惯例，实现此接口的类应使用公共方法覆盖 Object.clone（该方法是受保护的）。有关覆盖此方法的详细信息，请参阅 Object.clone()。
 * </p>
 * <p>
 * 请注意，该接口不包含 clone 方法。因此，仅仅因为对象实现了该接口，并不能克隆该对象。即使通过反射调用 clone 方法，也不能保证一定会成功。
 * </p>
 * <p>
 * Object 类中定义了 protected native Object clone() throws CloneNotSupportedException。
 * 当你调用 clone() 时：
 *     如果类没有实现 Cloneable，clone() 会抛出 CloneNotSupportedException；
 *     如果类实现了 Cloneable，clone() 才会执行，并返回一个浅拷贝（shallow copy）的新对象（如果要实现深拷贝, 需要自己重写Object类的clone方法）。
 *
 * 所以 Cloneable 本质上是一个"许可开关"，而不是一个提供克隆能力的接口。
 * </p>
 *
 * @author  unascribed
 * @see     java.lang.CloneNotSupportedException
 * @see     java.lang.Object#clone()
 * @since   JDK1.0
 */
public interface Cloneable {
}
