package com.jera.util;

public class StringUtils
{
	/** Encode non-printable ascii characters as \UXXX escapes */
	public static String unicodeEscapeString(String s)
	{
		StringBuffer buf = new StringBuffer(s.length());
		char c;
		for (int i = 0; i < s.length(); i++) {
			c = s.charAt(i);
			if (c >= ' ' && c <= '~' && c != '\\') {
				buf.append(c);
			}
			else {
				buf.append("\\" +
					(c < 0x1000 ? "0" : "") +
					(c < 0x0100 ? "0" : "") +
					(c < 0x0010 ? "0" : "") +
					Integer.toHexString(c));
			}
		}
		return buf.toString();
	}

	public static String unicodeDisplayString(String s)
	{
		StringBuffer buf = new StringBuffer(s.length());
		char c;
		for (int i = 0; i < s.length(); i++) {
			c = s.charAt(i);
			if (c >= ' ' && c <= '~' && c != '\\') {
				buf.append(c);
			}
			else {
				buf.append("\\" +
					(c < 0x1000 ? "0" : "") +
					(c < 0x0100 ? "0" : "") +
					(c < 0x0010 ? "0" : "") +
					Integer.toHexString(c));
			}
			if (c == '\n') {
				buf.append(c);
			}
		}
		return buf.toString();
	}

	public static String unicodeUnescapeString(String s)
	{
		StringBuffer buf = new StringBuffer(s.length());
		char c;
		for (int i = 0; i < s.length(); i++) {
			c = s.charAt(i);
			if (c != '\\') {
				buf.append(c);
			}
			else {
				String hexNum = s.substring(i+1, i+5);
				c = (char) (Integer.parseInt(hexNum, 16));
				buf.append(c);
				i += 4;
			}
		}
		return buf.toString();
	}

}