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
public class MessageDialog extends Frame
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
	 *	Show dialog, and block until the user responds.
	 *
	 *	@param s	the message to show in the dialog.
	 */
	public static void showDialog(String s)
	{
		MessageDialog m = new MessageDialog(s);
		m.show();
		synchronized(m) {
			try {
				m.wait();
			}
			catch (InterruptedException e)
			{ /* no action, just break out of wait */ }
		}
	}
	
	/**
	 *	Create a dialog showing a message.
	 *
	 *	@param s	message to show
	 */
	public MessageDialog(String s)
	{
		super(title);
		message = s;
		GridBagLayout gbl = new GridBagLayout();
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridwidth = GridBagConstraints.REMAINDER;
		this.setLayout(new GridBagLayout());
		this.add(new TextArea(s, 4, 40, TextArea.SCROLLBARS_VERTICAL_ONLY), gbc);
		Button b = new Button("OK");
		b.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
//		System.out.println("actionPerformed Thread = " + Thread.currentThread().getName());
							dispose();	 // App.this.search()
						}
					}
				);
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.gridwidth = 1;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = new Insets(10, 10, 10, 10);
		this.add(b, gbc);
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				dispose();
			}
			public void windowClosed(WindowEvent e) {
				synchronized(MessageDialog.this) {
					MessageDialog.this.notify();
				}
			}
		});
		this.pack();
		this.centerWindow();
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