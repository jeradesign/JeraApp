/* $Id$ */
 
/*
 * Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.app;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;	// package name du jour

public class DocJFrame extends JFrame implements IDocWindow
{
	private IDocModel theDoc;

	public DocJFrame(IDocModel aDoc)
	{
		super();
		initialize(aDoc);
	}
	
	public DocJFrame(IDocModel aDoc, String title)
	{
		super(title);
		initialize(aDoc);
	}

	private void initialize(IDocModel aDoc)
	{
		theDoc = aDoc;
//		System.out.println("Adding WindowListener");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e)
			{
if (false) {
				System.out.println("before requestClose()");
}
				requestClose();
			}
		});
	}

	public void doLayout() {
		createMenuBar();	// Create menubar here instead of constructor,
							// so DocJFrame subclass is fully initialized.
		super.doLayout();
	}

	public IDocModel getDocument()
	{
		return theDoc;
	}
	
	public void setDocument(IDocModel newDocModel)
	{
		theDoc = newDocModel;
	}
	
	public void createMenuBar()
	{
		JMenuBar mbar = new JMenuBar();

		JMenu fileMenu = new JMenu("File");
		JMenuItem newItem = new JMenuItem("New");
		JMenuItem openItem = new JMenuItem("Open");
		JMenuItem closeItem = new JMenuItem("Close");
		JMenuItem saveItem = new JMenuItem("Save");
		JMenuItem quitItem = new JMenuItem("Quit");
		fileMenu.add(newItem);
		fileMenu.add(openItem);
		fileMenu.add(closeItem);
		fileMenu.add(saveItem);
		fileMenu.add(quitItem);
		mbar.add(fileMenu);
		
		JMenu editMenu = new JMenu("Edit");
		JMenuItem undoItem = new JMenuItem("Undo");
		JMenuItem cutItem = new JMenuItem("Cut");
		JMenuItem copyItem = new JMenuItem("Copy");
		JMenuItem pasteItem = new JMenuItem("Paste");
		editMenu.add(undoItem);
		editMenu.add(cutItem);
		editMenu.add(copyItem);
		editMenu.add(pasteItem);
		mbar.add(editMenu);
		
		setJMenuBar(mbar);
	}
	
	public boolean requestClose()
	{
if (false) {
		System.out.println("inside of requestClose()");
}
		if (theDoc.closeDocWindow(this)) {
if (false) {
			System.out.println("Closing Frame...");
}
			this.dispose();
			theDoc.onDocWindowClosed(this);
			return true;
		}
		else {
if (false) {
			System.out.println("Not closing Frame...");
}
			return false;
		}
	}
	
	public void paint(Graphics g)
	{
		Application.getApplication().hideSplash();
		super.paint(g);
	}
}