/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */
 
package com.jera.app;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

import com.jera.util.VectorEnumeration;

/**
 * An abstract base class for Applications that have Documents and Windows.
 *
 * <P>
 * Responsibilities:
 * <UL>
 * <LI>Track all Documents open in the application.
 * <LI>Track all DocWindows open in the application.
 * </UL>
 * 
 * @author John Brewer
 * @version $Release$, $Date$
 *
 * @see com.jera.app.Application
 * @see com.jera.app.Document
 */
public abstract class DocApplication extends Application
{
	/**
	 * list of all DocWindows know to application.
	 * This will be used by "Quit" and "Close All" actions someday.
	 */
	protected Vector windowList = new Vector();
	
	abstract public IDocModel newDocument();
	
	abstract public IDocModel openDocument();

	/* Documents know how to save and close themselves */
	
	public void closeAllWindows() throws IOException, CancelledException
	{
		Enumeration e = listDocWindows();
		while (e.hasMoreElements())
		{
			IDocWindow w = (IDocWindow) e.nextElement();
			w.requestClose();
		}
	}
	
	/** 
	 * Add a DocWindow to the global DocWindow list.
	 * The global DocWindow list will be used for
	 * "Quit" and "Close All" handlers.
	 *
	 * @param w the DocWindow to add
	 */
	public void addDocWindow(IDocWindow w)
	{
		windowList.addElement(w);
	}
	
	/**
	 * Remove a DocWindow from the global DocWindow list.
	 * The global DocWindow list will be used for
	 * "Quit" and "Close All" handlers.
	 *
	 * @param w the DocWindow to remove
	 */
	public void removeDocWindow(IDocWindow w)
	{
		windowList.removeElement(w);
		if (windowList.size() == 0)
			onLastWindowClosed();
	}
	
	/**
	 * List all registered DocWindows.
	 *
	 * @return an enumeration of the global DocWindow list
	 */
	public Enumeration listDocWindows()
	{
		return new VectorEnumeration(windowList);
	}
	
	/**
	 * Event hook called when the last window is removed from the
	 * global DocWindow list. The default implementation causes the
	 * application to exit. Override this method in a subclass to
	 * set your own policy.
	 */
	protected void onLastWindowClosed()
	{
		endApplication();
	}
	
	public boolean onQuit() throws IOException, CancelledException
	{
		closeAllWindows();
		return super.onQuit();
	}
	
	public void beginApplication()
	{
		super.beginApplication();
		newDocument();
	}
}