package com.jera.awt;

import java.awt.*;
import java.awt.event.*;

public class Splash extends Window
{
	private static Frame owner = new Frame("Splash Screen Owner");
	private String splashString;
	protected String messageString;
	
	public void paint(Graphics g)
	{
		FontMetrics fm = g.getFontMetrics();
		int width = fm.stringWidth(splashString);
		width = (getSize().width - width)/2;
		g.drawString(splashString, width, 100);
		g.drawString(messageString, 10, 190);
	}
	
	public Splash(String appName, String message, Frame parent)
	{
		super((parent != null) ? parent : owner );
		splashString = appName;
		messageString = message;
		centerWindow(512,256);
		addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				dispose();
			}
		});
	}
	
	public void centerWindow(int width, int height)
	{
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int x = (screenSize.width - width) / 2;
		int y = (screenSize.height - height) / 2;
		
		setBounds(x, y, width, height);
	}
}