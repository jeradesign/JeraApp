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
import java.util.Enumeration;

import com.sun.java.swing.*;
import com.sun.java.swing.event.*;
import com.sun.java.swing.text.*;

import com.jera.app.*;
import com.jera.util.SingletonEnumeration;

public class TextDocument extends BasicDocument
{
	private StyledDocument theTextDocument;
	private EditorKit theKit = new StyledEditorKit();
	
	public TextDocument(SDITextApplication app)
	{
		super(app);
		theTextDocument = new DefaultStyledDocument();
		theTextDocument.addDocumentListener(new DocumentListener() {
			public void changedUpdate(DocumentEvent e) { modified(); }
			public void insertUpdate(DocumentEvent e) { modified(); }
			public void removeUpdate(DocumentEvent e) { modified(); }
		});
	}
	
	public DocWindow doCreateDocWindow()
	{
		TextDocWindow win;

		win = new TextDocWindow(this, "Text Document");
		win.show();
		return win;
	}
	
	public void saveDocument()
	{
		try {
			FileWriter fw = new FileWriter("foo");
			theKit.write(fw, theTextDocument,  0, theTextDocument.getLength());
			fw.close();
			}
		catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Couldn't save file: " + e,
				"Error Saving File", JOptionPane.ERROR_MESSAGE);
		}
		catch (BadLocationException e) {
			JOptionPane.showMessageDialog(null, "Attempted to save from bad location in document.",
				"Error Saving File", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public StyledDocument getTextDocument()
	{
		return theTextDocument;
	}
}