/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */
 
package com.jera.app;

import java.io.*;
import java.util.Enumeration;
/**
 *	A Document Model.
 *	Responsibilities:
 *	<UL>
 *	<LI>Track all windows on this model.</LI>
 *	<LI>Handle saving and exporting (loading is handled by constructor).</LI>
 *	<LI>Track the local file (if any) that the DocModel was loaded from.</LI>
 *	<LI>No GUI responsibilities whatsoever!  Will call back to IDocWindow for "Save changes..."</LI>
 */
public interface IDocModel
{
	Enumeration listDocWindows();
	IDocWindow createDocWindow();
	void addDocWindow(IDocWindow w);
	void removeDocWindow(IDocWindow w) throws IOException, CancelledException;
//	void loadDocument();
	void save() throws IOException, CancelledException;
	void saveAs(File f) throws IOException;
	void saveCopyAs(File f) throws IOException;
	void export(File f, String mimeType) throws IOException;
	boolean isModified();
	File getFile();
	String getWindowTitle();
	String getTitle();
	void setTitle(String theTitle);
}