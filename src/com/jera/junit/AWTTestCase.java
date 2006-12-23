/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.junit;

import java.awt.*;

import junit.framework.*;

/**
 *	An extension of TestCase to provide common asserts for
 *	AWT components.
 */
public abstract class AWTTestCase extends TestCase
{
	public static final int MINIMUM_REASONABLE_HEIGHT = 3;
	public static final int MINIMUM_REASONABLE_WIDTH = 3;
	
	
	public AWTTestCase(String name)
	{
		super(name);
	}
	 
	/**
	 *	Run through all "reasonableness" checks for a given component.
	 */
	public static void assertIsReasonable(Component c)
	{
		assertNotNull(c);
		assertIsReasonableSize(c);
//		assertChildrenWithinBounds(c);	// YAGNI (so far)
//		assertChildrenVisible(c);		// YAGNI (so far)
	}
	
	/**
	 *	Check for tiny components.  This is typically caused by
	 *	a failure to pack() a container.
	 */
	public static void assertIsReasonableSize(Component c)
	{
		Dimension size = c.getSize();
		if (size.height < MINIMUM_REASONABLE_HEIGHT
			|| size.width < MINIMUM_REASONABLE_WIDTH) {
			fail("Component " + c + " is not a reasonable size!");
		}
	}
	
//	YAGNI (so far)
//	/**
//	 *	If component is a container, verify that each child is within
//	 *	the parent bounds.  This test may produce a false positive
//	 *	for containers such as ScrollPane and JScrollPane, which
//	 *	already 
//	 */
//	public static void assertChildrenWithinBounds(Component c)
//	{
//	}
}