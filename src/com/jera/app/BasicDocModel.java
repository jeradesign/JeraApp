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
	}
	
	public void removeDocWindow(IDocWindow window) throws IOException, CancelledException
	{
		// assert(windowList.contains(window));
		if (windowList.size() == 1) {
			if (isModified() && window.askSaveChanges(getFile())) {
				save();
			}
		}
		windowList.removeElement(window);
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
	
	public void onDocWindowClosed(IDocWindow w) throws IOException, CancelledException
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
	
	public File getFile()
	{
		return theFile;
	}
	
	protected void setFile(File newFile)
	{
		theFile = newFile;
	}
	
	
	private File theFile;
	
	public void save() throws IOException, CancelledException
	{
		if (getFile() == null) {
			IDocWindow idw = (IDocWindow)(windowList.firstElement());
			setFile(idw.askSaveFileName());
		}
		saveCopyAs(getFile());
		clearModified();
	}
	
	public void saveAs(File f) throws IOException
	{
		saveCopyAs(f);
		setFile(f);
	}
}
