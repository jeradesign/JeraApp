package com.jera.debug;

import java.util.Enumeration;
import java.util.Properties;

public class DumpProperties
{
	public static void dumpProperties(Properties props) {
		Enumeration enum = props.propertyNames();
		while (enum.hasMoreElements()) {
			String key = (String) (enum.nextElement());
			String value = props.getProperty(key);
			System.out.println(key + " = " + value);
		}
	}
}