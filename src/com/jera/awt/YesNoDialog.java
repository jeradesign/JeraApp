/*	$Id$	*/
 
/*
 *	Copyright (c) 1998,1999 John Brewer dba Jera Design
 *
 *	You may use and redistribute this software under the terms
 *	of the Perl Artistic License. See the file "readme.txt" that
 *	came with this source distribution for details.
 */

package com.jera.awt;

import java.awt.*;
import java.awt.event.*;

/**
 *	Put up a thread-safe message dialog.  This is probably overkill,
 *	but seemed like a good idea at the time (summer '98).
 *
 *	<P>Responsibilites:
 *	<UL>
 *	<LI>Display an arbitrarily long message in a dialog.
 *	<LI>Block the calling thread until the dialog is dismissed.
 *	</UL>
 */
public class YesNoDialog extends Dialog
{
	private String message;
	static private String title;
	
	/**
	 *	Set the default title for this dialog.
	 *
	 *	@param s	new default title for this dialog.
	 */
	public static void setDefaultTitle(String s)
	{
		title = s;
	}
	
	/**
	 *	Get the default title for this dialog.
	 */
	public static String getDefaultTitle()
	{
		return title;
	}
	
	/**
	 *	Create a dialog showing a message.
	 *
	 *	@param s	message to show
	 */
	public YesNoDialog(Frame parent, String s, boolean modal)
	{
		super(parent, title, modal);
		message = s;
		this.add(new TextArea(s, 4, 40, TextArea.SCROLLBARS_VERTICAL_ONLY), "Center");

		Panel p = new Panel();

		Button b = new Button("Yes");
		b.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				result = true;
				dispose();	 // App.this.search()
			}
		});
		p.add(b);

		b = new Button("No");
		b.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				result = false;
				dispose();	 // App.this.search()
			}
		});
		p.add(b);

		this.add(p, "South");

		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				result = false;
				dispose();
			}
		});
		this.pack();
		this.centerWindow();
	}
	
	private boolean result = false;
	
	public boolean getResult()
	{
		return result;
	}

	public void centerWindow()
	{
		Rectangle dialogSize = this.getBounds();
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int x = (screenSize.width - dialogSize.width) / 2;
		int y = (screenSize.height - dialogSize.height) / 2;
		
		setBounds(x, y, dialogSize.width, dialogSize.height);
	}
}