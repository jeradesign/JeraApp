// $Id$

/*
 *	Copyright 1998 by John Brewer DBA Jera Design
 */

package com.jera.app;

import java.util.Enumeration;
import java.util.Vector;
import com.sun.java.swing.*;

import com.jera.util.VectorEnumeration;

/**
 *	A generic application base class.
 */

public class Application
{
	private static Application theApplication = null;
	private static Vector singletonRegistry = new Vector();
	private Vector windowList = new Vector();
	
	public static Application getApplication()
	{
		return theApplication;
	}
	
	public static void anchorSingleton(Object o)
	{
		singletonRegistry.addElement(o);
	}
	public static void unanchorSingleton(Object o)
	{
		singletonRegistry.removeElement(o);
	}
	
	public boolean onQuit()
	{
		return true;
	}
	
	public void start()
	{
	}
	
	public void addWindow(DocWindow w)
	{
		windowList.addElement(w);
	}
	
	public void removeWindow(DocWindow w)
	{
		windowList.removeElement(w);
		if (windowList.size() == 0)
			onLastWindowClosed();
	}
	
	public Enumeration listWindows()
	{
		return new VectorEnumeration(windowList);
	}
	
	protected void onLastWindowClosed()
	{
		System.exit(0);
	}
}