/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.app;

import java.awt.print.PrinterException;

/**
 * Abstract document view.
 * This is an interface because it needs to work with
 * Components and JComponents of all flavors.
 *
 * <P>
 * Responsibilities:
 * <UL>
 * <LI>Keep track of the associated Document.
 * </UL>
 * 
 * @author John Brewer
 * @version $Release$, $Date$
 *
 * @see com.jera.app.Application
 * @see com.jera.app.Document
 */

public interface IDocView
{
	IDocModel getDocModel();
	void onPrint() throws PrinterException;
}