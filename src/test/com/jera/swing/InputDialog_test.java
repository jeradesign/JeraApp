/* $Id$ */
 
/*
 * Copyright (c) 2000 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package test.com.jera.swing;

import junit.framework.*;

import com.jera.junit.AWTTestCase;
import com.jera.swing.InputDialog;

public class InputDialog_test extends AWTTestCase
{
	public InputDialog_test(String s)
	{
		super(s);
	}
	
	public void testInputDialog() throws Throwable
	{
		InputDialog id = new InputDialog(null, "title", false, "message", "default text", "Ok", "Cancel");
		id.show();
		assertIsReasonable(id);
		id.dispose();
	}
	
	
	public static Test suite()
	{ 
		return new TestSuite(InputDialog_test.class); 
	}
}