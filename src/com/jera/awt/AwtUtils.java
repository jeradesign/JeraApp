/* $Id$ */
 
/*
 * Copyright (c) 2000 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */
 
package com.jera.awt;

import java.awt.*;

import com.jera.app.Application;

/**
 *	Catch-all class for static AWT Utility methods.
 */
public class AwtUtils
{
	/** Invisible dummy Frame for rooting dialogs */
	private static Frame s_dummyFrame;

	public static void centerComponentOnParent(Component child, Component parent) {
		if (parent == null) {
			parent = getDummyFrame();
		}

		Rectangle childRect = child.getBounds();
		Rectangle parentRect = parent.getBounds();
		int x = parentRect.x + (parentRect.width - childRect.width) / 2;
		int y = parentRect.y + (parentRect.height - childRect.height) / 2;
		
		child.setBounds(x, y, childRect.width, childRect.height);
	}
	
	/**
	 *	Return a singleton invisible dummy frame that can be used to
	 *	parent dialogs.  (Creates the frame if not already created.)
	 */
	public static Frame getDummyFrame()
	{
		if (s_dummyFrame == null) {
			s_dummyFrame = new Frame("Invisible Application Dummy Frame");
			Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
			s_dummyFrame.setBounds(0, 0, d.width, d.height);
		}
		return s_dummyFrame;
	}
}