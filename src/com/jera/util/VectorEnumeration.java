package com.jera.util;

import java.util.Enumeration;
import java.util.NoSuchElementException;
import java.util.Vector;

public class VectorEnumeration implements Enumeration
{
	private Vector theVec;
	
	public VectorEnumeration(Vector vec)
	{
		theVec = vec;
	}

	private int pass = 0;
	
	public boolean hasMoreElements()
	{
		return (pass < theVec.size());
	}
	
	public Object nextElement()
	{
		if (pass < theVec.size()) {
			return theVec.elementAt(pass++);
		}
		else {
			throw new NoSuchElementException(
				"Read off end of VectorEnumeration: pass" + pass + " >= size " + theVec.size());
		}
	}
}