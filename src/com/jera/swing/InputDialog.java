/* $Id$ */
 
/*
 * Copyright (c) 2000 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import com.jera.app.Application;
import com.jera.awt.AWTUtils;

public class InputDialog extends JDialog
{
	private JTextPane m_message;
	private JScrollPane m_scroll;
	private JTextArea m_input;
	private JButton m_okButton;
	private JButton m_cancelButton;
	private JPanel m_buttonPanel;
	/** button that caused dialog to be dismissed */
	private Object m_hitButton;
	private ActionListener m_actionListener;
	
	private static final Border s_border = new EmptyBorder(10, 10, 10, 10);
	
	public static final int OK_BUTTON = 1;
	public static final int CANCEL_BUTTON = 2;
	
	public static String showInputDialog(String title, String message, String defaultText,
		String okButtonText, String cancelButtonText)
	{
		InputDialog id = new InputDialog(null, title, true, message, defaultText,
			okButtonText, cancelButtonText);
		id.show();
		String result = null;
		if (id.getHitButton() == OK_BUTTON) {
			result = id.getInput();
		}
		else if (id.getHitButton() == CANCEL_BUTTON) {
			result = null;
		}
		else {
			throw new RuntimeException("unexpected value for getHitButton() == " + id.getHitButton());
		}
		id.dispose();
		return result;
	}
	
	public InputDialog(Frame parent, String title, boolean modal,
		String message, String defaultText, String okButtonText, String cancelButtonText)
	{
		super(parent == null ? AWTUtils.getDummyFrame() : parent,
			title, modal);
		
		m_message = new JTextPane();
		m_message.setPreferredSize(new Dimension(200,100));
		m_message.setText(message);
		m_message.setEditable(false);
		m_message.setBorder(s_border);
		m_input = new JTextArea(defaultText, 10, 70);
		m_scroll = new JScrollPane(m_input);
		m_scroll.setBorder(s_border);
		m_scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		m_scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		m_okButton = new JButton(okButtonText);
		m_actionListener = new InputDialogActionListener();
		m_okButton.addActionListener(m_actionListener);
		m_cancelButton = new JButton(cancelButtonText);
		m_cancelButton.addActionListener(m_actionListener);
		m_buttonPanel = new JPanel();
		m_buttonPanel.add(m_okButton);
		m_buttonPanel.add(m_cancelButton);
		this.getContentPane().add(m_message, "North");
		this.getContentPane().add(m_scroll, "Center");
		this.getContentPane().add(m_buttonPanel, "South");
		
		this.pack();
		
		m_input.requestFocus();
		
		AWTUtils.centerComponentOnParent(this, parent);
	}
	
	public String getInput()
	{
		return m_input.getText();
	}
	
	public int getHitButton()
	{
		if (m_hitButton == m_okButton) {
			return OK_BUTTON;
		}
		else if (m_hitButton == m_cancelButton) {
			return CANCEL_BUTTON;
		}
		else if (m_hitButton == null) {
			return CANCEL_BUTTON;
		}
		else {
			throw new RuntimeException("unexpected value for m_hitButton == " + m_hitButton);
		}
	}
	
	private class InputDialogActionListener implements ActionListener
	{
		public void actionPerformed(ActionEvent ae)
		{
			m_hitButton = ae.getSource();
			InputDialog.this.hide();
		}
	}
}