package com.jera.app;

import java.util.Enumeration;
import java.awt.Window;

public abstract class DocApplication extends Application
{
	abstract public Document newDocument();
	
	abstract public Document openDocument();

	/* Documents know how to save and close themselves */
	
	public void closeAllWindows()
	{
		Enumeration e = listDocWindows();
		while (e.hasMoreElements())
		{
			Window w = (Window) e.nextElement();
			w.dispose();
		}
	}
	
	abstract public Enumeration listDocuments();
	abstract public Enumeration listDocWindows();
	
	public boolean onQuit()
	{
		closeAllWindows();
		return super.onQuit();
	}
	
	public void start()
	{
		newDocument();
	}
}