/* $Id$ */
 
/*
 * Copyright (c) 2000 John Brewer dba Jera Design
 *
 * You may use and redistribute this software under the terms
 * of the Perl Artistic License. See the file "readme.txt" that
 * came with this source distribution for details.
 */

package test.com.jera.junit;

import java.awt.*;

import junit.framework.*;
import com.jera.junit.AWTTestCase;

public class AWTTestCase_test extends AWTTestCase
{
	public AWTTestCase_test(String s)
	{
		super(s);
	}
	
	public void testInputDialog() throws Throwable
	{
		try {
			Frame f = null;
			try {
				assertIsReasonable(f);
				throw new TestException("Failure to fail on null Component.");
			}
			catch (AssertionFailedError afe) {
				// ignore
			}

			f = new Frame("AWTTestCase_test Frame");
			f.add(new Button("Foo"), "Center");
			try {
				assertIsReasonable(f);
				throw new TestException("Failure to fail on unreaonably sized Component.");
			}
			catch (AssertionFailedError afe) {
				// ignore
			}
			f.pack();
			assertIsReasonable(f);	// should really be reasonable now!			
		}
		
		catch (TestException te) {
			fail(te.getMessage());
		}
	}
	
	
	public static Test suite()
	{ 
		return new TestSuite(AWTTestCase_test.class); 
	}
	
	public class TestException extends Exception
	{
		public TestException(String s)
		{
			super(s);
		}
	}
}