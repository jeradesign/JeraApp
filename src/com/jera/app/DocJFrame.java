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
import java.io.*;

import javax.swing.*;	// package name du jour

public abstract class DocJFrame extends JFrame implements IDocWindow
{
	private IDocModel theDoc;

	protected static JFileChooser fc = new JFileChooser();

	// Accessor hack for javac inner class protected member visibility bug.
	public static JFileChooser getFileChooser() { return fc; }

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
				try {
					requestClose();
				}
				catch (Exception ex) {
					Application.handleError(ex);
				}
			}
		});
		
		((DocApplication)(Application.getApplication())).addDocWindow(this);
	}

	public void doLayout() {
		createMenuBar();	// Create menubar here instead of constructor,
							// so DocJFrame subclass is fully initialized.
		super.doLayout();
	}

	public IDocModel getDocModel()
	{
		return theDoc;
	}
	
	public void setDocModel(IDocModel newDocModel) throws IOException, CancelledException
	{
		if (theDoc != null) {
			theDoc.removeDocWindow(this);
		}
		theDoc = newDocModel;
		if (theDoc != null) {
			theDoc.addDocWindow(this);
		}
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
	
	public void requestClose() throws IOException, CancelledException
	{
		theDoc.removeDocWindow(this); // may throw CancelledException

		((DocApplication)(Application.getApplication())).removeDocWindow(this);
		this.dispose();
		theDoc = null;	// TODO: more work to avoid object retention.
	}
	
	public boolean askSaveChanges(File f) throws CancelledException
	{
        String string1 = "Save";
        String string2 = "Discard";
        String string3 = "Cancel";
        Object[] options = {string1, string2, string3};
        switch (JOptionPane.showOptionDialog((Frame) this,
                        "Save changes before closing?",
                        "Save Changes?",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        string3)) {
		case JOptionPane.YES_OPTION:
			return true;
		case JOptionPane.NO_OPTION:
			return false;
		default:
			throw new CancelledException();
		}
	}
	
	public File askSaveFileName() throws CancelledException
	{
		if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
			return fc.getSelectedFile();
		}
		else {
			throw new CancelledException();
		}
	}
	
	public void paint(Graphics g)
	{
		if (Application.getApplication().isSplashShowing()) {
			SwingUtilities.invokeLater(new Runnable() {
				public void run() {
					Application.getApplication().hideSplash();
				}
			});
		}
		super.paint(g);
	}
}