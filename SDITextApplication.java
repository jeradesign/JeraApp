/* $Id$ */
 
/*
 * Copyright (c) 1998 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

import com.jera.app.*;

public class SDITextApplication extends SDIApplication
{
	public static void main(String[] args)
	{
		SDITextApplication myApp = new SDITextApplication();
		myApp.beginApplication();
	}
	
	protected Document doCreateDocument()
	{
		return new TextDocument(this);
	}
	
	protected Document doOpenDocument()
	{
		return new TextDocument(this);
	}
	
	public String getShortApplicationName()
	{
		return "JeraText";
	}
}