package com.jera.awt;

import java.awt.*;
import java.awt.event.*;

public class Splash extends Window
{
	protected String splashString;
	protected String messageString;
	
	public void paint(Graphics g)
	{
		FontMetrics fm = g.getFontMetrics();
		int width = fm.stringWidth(splashString);
		width = (getSize().width - width)/2;
		g.drawString(splashString, width, 100);
		g.drawString(messageString, 10, 246);
	}
	
	public Splash(String appName, String appVersion, String message, Frame parent)
	{
		super((parent != null) ? parent : AWTUtils.getDummyFrame());
		splashString = appName + " version " + appVersion;
		messageString = message;
		setSize(512,256);
		AWTUtils.centerComponentOnParent(this, parent);
		addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				dispose();
			}
		});
	}
}