package com.jera.app;

import java.awt.Window;
import java.util.Enumeration;

import com.jera.util.SingletonEnumeration;

public abstract class SDIApplication extends DocApplication
{
	public Document theDoc = null;
	public DocWindow theWin = null;
	
	public Document newDocument()
	{
		if (theDoc == null || theWin == null) {
			theDoc = onNewDocument();
			theWin = theDoc.newWindow();
			return theDoc;
		}
		else {
			throw new RuntimeException("Attempted to create second document in SDI Applicaton!");
		}			
	}
	
	public Document openDocument()
	{
		return onOpenDocument();
	}
	
	public Enumeration listDocuments()
	{
		return new SingletonEnumeration(theDoc);
	}

	public Enumeration listDocWindows()
	{
		return new SingletonEnumeration(theWin);
	}
	
	abstract protected Document onNewDocument();
	abstract protected Document onOpenDocument();
}