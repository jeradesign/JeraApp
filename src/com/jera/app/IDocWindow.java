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
}