/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */
 
package com.jera.app;

import java.util.Enumeration;

public interface Document
{
	public Enumeration listDocWindows();
	public DocWindow createDocWindow();
	public void addDocWindow(DocWindow w);
	public void removeDocWindow(DocWindow w);
	public boolean closeDocWindow(DocWindow w);
	public void onDocWindowClosed(DocWindow w);
//	public void loadDocument();
	public void saveDocument();
	public boolean isModified();
}