package com.jera.app;

import java.awt.*;
import java.awt.event.*;

import com.sun.java.swing.*;	// package name du jour

public class DocJFrame extends JFrame implements DocWindow
{
	private Document theDoc;

	public DocJFrame(Document aDoc)
	{
		super();
		initialize(aDoc);
	}
	
	public DocJFrame(Document aDoc, String title)
	{
		super(title);
		initialize(aDoc);
	}

	private void initialize(Document aDoc)
	{
		theDoc = aDoc;
		System.out.println("Adding WindowListener");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e)
			{
				System.out.println("before requestClose()");
				requestClose();
			}
		});
	}
	
	public Document getDocument()
	{
		return theDoc;
	}
	
	public boolean requestClose()
	{
		System.out.println("inside of requestClose()");
		if (theDoc.closeWindow(this)) {
			System.out.println("Closing Frame...");
			this.dispose();
			theDoc.windowClosed(this);
			return true;
		}
		else {
			System.out.println("Not closing Frame...");
			return false;
		}
	}
}