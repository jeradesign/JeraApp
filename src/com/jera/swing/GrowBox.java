package com.jera.swing;

import java.awt.*;
import javax.swing.*;

/**
 *	Take up the space in the lower right-hand corner of a window.
 *	A MacOS window overwrites this area with its grow box.
 *	This component makes sure no important information is written.
 */

public class GrowBox extends JComponent
{
	public static final Dimension GROWBOX_SIZE = new Dimension(16, 16);

	public GrowBox()
	{
		super();
		setMinimumSize(GROWBOX_SIZE);
		setMaximumSize(GROWBOX_SIZE);
		setPreferredSize(GROWBOX_SIZE);
	}

	public void paintComponent(Graphics g)
	{
	}
}