/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */
 
package com.jera.app;

import java.io.OutputStream;
import java.util.Enumeration;

public interface IDocModel
{
	public Enumeration listDocWindows();
	public IDocWindow createDocWindow();
	public void addDocWindow(IDocWindow w);
	public void removeDocWindow(IDocWindow w);
	public boolean closeDocWindow(IDocWindow w);
	public void onDocWindowClosed(IDocWindow w);
	public void onPrint();
//	public void loadDocument();
	public void saveDocument();
	public void saveDocument(OutputStream os);
	public void exportDocument(OutputStream os, String mimeType);
	public boolean isModified();
}