/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.app;

import java.awt.Window;
import java.util.Enumeration;

import javax.swing.*;

import com.jera.util.SingletonEnumeration;

public abstract class SDIApplication extends DocApplication
{
	private IDocModel theDoc;
	private IDocWindow theWin;

	public IDocModel newDocument()
	{
		if (theDoc == null || theWin == null) {
			theDoc = doCreateDocument();
			theWin = theDoc.createDocWindow();
			return theDoc;
		}
		else {
			throw new RuntimeException("Attempted to create second document in SDI Applicaton!");
		}			
	}
	
	public IDocModel openDocument()
	{
		return doOpenDocument();
	}
	
	public Enumeration listDocuments()
	{
		return new SingletonEnumeration(theDoc);
	}

	public Enumeration listDocWindows()
	{
		return new SingletonEnumeration(theWin);
	}
	
	protected IDocModel doCreateDocument()
	{
		return new BasicDocModel(this);	// override with something more interesting!
	}
	protected IDocModel doOpenDocument()
	{
		return new BasicDocModel(this); // override with something more interesting!
	}
	
	protected void doReportError(String s)
	{
		JOptionPane.showMessageDialog(null, s);
    }
}