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
	public GrowBox()
	{
		super();
		setMinimumSize(new Dimension(1, 1));
	}

	public void paintComponent(Graphics g)
	{
	}
}