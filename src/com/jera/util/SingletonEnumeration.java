/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package com.jera.util;

import java.util.Enumeration;
import java.util.NoSuchElementException;

public class SingletonEnumeration implements Enumeration
{
	private Object theObj;
	
	public SingletonEnumeration(Object obj)
	{
		theObj = obj;
	}

	private int pass = 0;
	
	public boolean hasMoreElements()
	{
		return (pass == 0);
	}
	
	public Object nextElement()
	{
		if (pass == 0) {
			pass++;
			return theObj;
		}
		else {
			throw new NoSuchElementException(
				"Attempted multiple nextElements on SingletonEnumeration!");
		}
	}
}