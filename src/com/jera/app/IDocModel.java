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
	public Enumeration listDocWindows();
	public IDocWindow createDocWindow();
	public void addDocWindow(IDocWindow w);
	public void removeDocWindow(IDocWindow w) throws IOException, CancelledException;
//	public void loadDocument();
	public void save() throws IOException, CancelledException;
	public void saveAs(File f) throws IOException;
	public void saveCopyAs(File f) throws IOException;
	public void export(File f, String mimeType) throws IOException;
	public boolean isModified();
	public File getFile();
	public String getWindowTitle();
}