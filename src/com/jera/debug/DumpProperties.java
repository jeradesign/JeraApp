package com.jera.debug;

import java.util.*;

import com.jera.util.StringUtils;
import com.jera.util.VectorSorter;

public class DumpProperties
{
	public static void dumpProperties(Properties props)
	{
		Enumeration enum = props.propertyNames();
		Vector v = new Vector();
		
		while (enum.hasMoreElements()) {
			v.addElement(enum.nextElement());
		}

		VectorSorter.sortStringVector(v);

		for (int i = 0; i < v.size(); i++) {
			String key = (String) v.elementAt(i);
			String value = props.getProperty(key);
			if (value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0) {
				value = StringUtils.unicodeEscapeString(value);
			}
			System.out.println(key + " = " + value);
		}
	}
}