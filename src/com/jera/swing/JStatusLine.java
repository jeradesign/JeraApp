package com.jera.swing;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

import com.jera.app.TaskMonitor;

/* $Id:  */

/*
 * Copyright (C) 2003 John Brewer dba Jera Design
 */

public class JStatusLine extends JPanel implements TaskMonitor {
	private JProgressBar progressBar;
	private JLabel message;
	private static final BoundedRangeModel DONE_MODEL
	        = new DefaultBoundedRangeModel(100, 0, 0, 100);

	public JStatusLine() {
		super();
		setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		progressBar = new JProgressBar(DONE_MODEL);
		progressBar.setMaximumSize(new Dimension(100, 16));
		add(progressBar);
		add(Box.createHorizontalStrut(5));
		message = new JLabel();
		add(message);
		add(Box.createHorizontalGlue());
		JButton gcButton = new JButton(new AbstractAction("GC") {
			public void actionPerformed(ActionEvent e) {
				System.gc();
			}
		});
		gcButton.setMaximumSize(new Dimension(100, 16));
		gcButton.setBorder(BorderFactory.createEmptyBorder());
//		add(gcButton);
		add(new GrowBox());
	}

	public void setMessage(String theMessage) {
		message.setText(theMessage);
	}

	public void startIndeterminateTask(String theMessage) {
		setMessage(theMessage);
		progressBar.setIndeterminate(true);
	}

	public void startBoundedTask(int theMax, String theMessage) {
		setMessage(theMessage);
		progressBar.setModel(new DefaultBoundedRangeModel(0, 0, 0, theMax));
		progressBar.setIndeterminate(false);
	}

	public void stopTask() {
		setMessage("");
		progressBar.setModel(DONE_MODEL);
		progressBar.setIndeterminate(false);
	}

	public void setStep(int stepValue, String theMessage) {
		setMessage(theMessage);
		progressBar.setValue(stepValue);
		progressBar.setIndeterminate(false);
	}
}
