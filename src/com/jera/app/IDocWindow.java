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

/**
 * Abstract document window.
 * This is an interface because it needs to work with Frame, 
 * JFrame, and JInternalFrame.
 *
 * <P>
 * Responsibilities:
 * <UL>
 * <LI>Close window when asked to do so.
 * (Close should follow standard window closing policy.)
 * <LI>Keep track of the associated Document.
 * <LI>Maintain its menubar.
 * </UL>
 * 
 * @author John Brewer
 * @version $Release$, $Date$
 *
 * @see com.jera.app.Application
 * @see com.jera.app.Document
 */

public interface IDocWindow
{
	public void requestClose() throws IOException, CancelledException;

	public boolean askSaveChanges(File f) throws CancelledException;

	public File askSaveFileName() throws CancelledException;

	public IDocModel getDocModel();
	
	/**
	 *	Create the initial menubar, along with any listeners needed
	 *	to keep it current.
	 */
	public void createMenuBar();

	/**
	 *	Rebuild the menubar.  The text of the menus should
	 *	reflect the current state of the IDocView.  Applications may
	 *	wish to register appropriate listeners to call rebuildMenus
	 *	as the state of the current IDocView changes.
	 */
	public void rebuildMenuBar();

	public IDocView getActiveDocView();
}