package com.jera.util;

import java.awt.Color;

public class ColorUtil
{
	/**
	 *	Convert a HTML color attribute into a valid Java Color.
	 *
	 *	@param s a valid HTML color attribute (RRGGBB, or a color name).
	 *	@returns the corresponding color.
	 */
	public static Color getColor(String s)
	{
		if (s.equals("blue"))
			return Color.blue;
		else if (s.equals("red"))
			return Color.red;
		else {
			Color c = Color.black;
			try {
				c = new Color(Integer.parseInt(s, 16));
			}
			catch (Throwable t) {}	// Leave color at default (black)
			return c;
		}
	}
}