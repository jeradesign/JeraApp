/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

import java.awt.*;
import com.sun.java.swing.*;

import com.jera.app.*;

public class TextDocWindow extends DocJFrame
{
	protected TextDocument theDocument;
	protected JScrollPane theScrollPane;
	protected JTextPane theEditorPane;

	public TextDocWindow(TextDocument doc, String title)
	{
		super(doc, title);
		System.out.println("entering TextDocWindow.<init>");
		theDocument = doc;
		this.setSize(640, 480);
		theEditorPane = new JTextPane(doc.getTextDocument());
		theScrollPane = new JScrollPane(theEditorPane);
		this.getContentPane().add(theScrollPane);
		System.out.println("exiting TextDocWindow.<init>");
	}
	
	public boolean requestSave()
	{
		return true;
	}

	public Document getDocument()
	{
		return theDocument;
	}
}