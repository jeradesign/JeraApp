/* $Id$ */

/*
 * Copyright (C) 2002 John Brewer dba Jera Design
 */
package com.jera.swing;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.swing.*;

public class JeraSwingUtils {
	public static void trySetDefaultLookAndFeelDecorated() {
		try {
			setDefaultLookAndFeelDecoratedOnClass(JFrame.class);
			setDefaultLookAndFeelDecoratedOnClass(JDialog.class);
		}
		catch (Exception e) {
			// fail silently on pre-1.4 VMs
		}
	}

	private static void setDefaultLookAndFeelDecoratedOnClass(Class JClass)
			throws NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		Class[] argTypes = new Class[] { Boolean.TYPE };
		Method method = JClass.getMethod("setDefaultLookAndFeelDecorated", argTypes);
		method.invoke(null, new Object[] { Boolean.TRUE });
	}
}
