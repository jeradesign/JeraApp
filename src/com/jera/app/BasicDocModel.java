/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */
 
package com.jera.app;

import java.awt.*;
import java.io.*;
import java.util.Enumeration;
import java.util.Vector;

import javax.swing.*;

import com.jera.app.*;
import com.jera.util.*;

/**
 * A simple implementation of the JeraApp DocModel interface.
 *
 * @author John Brewer
 * @version $Revision$, $Date$
 */
public abstract class BasicDocModel implements IDocModel
{
	private Vector windowList = new Vector();
	private boolean modifiedFlag = false;
	
	public Enumeration listDocWindows()
	{
		return new VectorEnumeration(windowList);
	}
	
	public void addDocWindow(IDocWindow window)
	{
		windowList.addElement(window);
		getApplication().addDocWindow(window);
	}
	
	public void removeDocWindow(IDocWindow window)
	{
		windowList.removeElement(window);
		getApplication().removeDocWindow(window);
	}
	
	public IDocWindow createDocWindow()
	{
		IDocWindow win;

		win = doCreateDocWindow();
		addDocWindow(win);
		return win;
	}
	
	protected IDocWindow doCreateDocWindow()
	{
		DocJFrame win;
		win = new DocJFrame(this, "Basic Document");	// override to something useful!
		win.show();
		return win;
	}
	
	public boolean closeDocWindow(IDocWindow w)
	{
		if (/* w == theWin && */ isModified()) {
            String string1 = "Save";
            String string2 = "Discard";
            String string3 = "Cancel";
            Object[] options = {string1, string2, string3};
            switch (JOptionPane.showOptionDialog((Frame) w,
                            "Save changes before closing?",
                            "Save Changes?",
                            JOptionPane.YES_NO_CANCEL_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            options,
                            string3)) {
			case JOptionPane.YES_OPTION:
				saveDocument();
				return true;
			case JOptionPane.NO_OPTION:
				return true;
			default:
				return false;
			}
		}
		return true;
	}
	
	public void onDocWindowClosed(IDocWindow w)
	{
		removeDocWindow(w);
	}
	
	public void modified()
	{
		modifiedFlag = true;
	}
	
	public boolean isModified()
	{
		return modifiedFlag;
	}

	protected void clearModified()
	{
		modifiedFlag = false;
	}
	
	public static DocApplication getApplication()
	{
		return (DocApplication)(Application.getApplication());
	}
}
