/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.text.*;

import com.jera.app.*;

public class TextDocWindow extends DocJFrame
{
	protected TextDocument theDocument;
	protected JScrollPane theScrollPane;
	protected JEditorPane theEditorPane;

	public TextDocWindow(TextDocument doc, String title)
	{
		super(doc, title);
		System.out.println("entering TextDocWindow.<init>");
		theDocument = doc;
		this.setSize(640, 480);
		theEditorPane = new JEditorPane();
		theEditorPane.setContentType("text/html");
		theScrollPane = new JScrollPane(theEditorPane);
		this.getContentPane().add(theScrollPane);
		System.out.println("exiting TextDocWindow.<init>");
	}
	
	public boolean requestSave()
	{
		EditorKit ek = theEditorPane.getEditorKit();
		javax.swing.text.Document doc = theEditorPane.getDocument();
		try {
			FileOutputStream fos = new FileOutputStream("savetest.html");
			ek.write(fos, doc, 0, doc.getLength());
		}
		catch (Exception e) {
			// TODO: Report error!
			e.printStackTrace();
		}
		return true;
	}

	public com.jera.app.Document getDocument()
	{
		return theDocument;
	}
}