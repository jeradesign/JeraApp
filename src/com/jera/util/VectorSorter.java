package com.jera.util;

import java.util.Vector;

public class VectorSorter
{
	public static void sortStringVector(Vector v)
	{
		for (int i = v.size() - 1; i > 0; i--) {
			for (int j = i - 1; j >= 0; j--) {
				String a = (String) v.elementAt(i);
				String b = (String) v.elementAt(j);
				if (a.compareTo(b) < 0) {
					v.setElementAt(a, j);
					v.setElementAt(b, i);
				}
			}
		}
	}
}