package test.com.jera.io;

import java.io.*;

import junit.framework.*;

import com.jera.io.SocketInputStreamReader;

public class SocketInputStreamReader_test extends TestCase {
	public SocketInputStreamReader_test(String s)
	{
		super(s);
	}

	private InputStream is;
	private SocketInputStreamReader sisr;
	public void setUp()
	{
		is = new ByteArrayInputStream("Hello\rWorld!\r\nHow\nAre\n\rYou?".getBytes());
		sisr = new SocketInputStreamReader(is);
	}
	
	public void test_read() throws IOException
	{
		char[] charArray = new char[6];
		
		assertTrue("Didn't read first char correctly",
			sisr.read() == 'H');
		sisr.read(charArray);
		String s = new String(charArray);
		assertTrue("Didn't read char array correctly",
			s.equals("ello\rW"));
		
		charArray = new char[21];
		charArray[20] = '*';	// should not be touched by read() below
		int len = sisr.read(charArray);
		assertEquals("Read too many characters",
			20, len);
		s = new String(charArray);
		assertEquals("Didn't read char array correctly",
			s, "orld!\r\nHow\nAre\n\rYou?*");
	}
	
	public void test_readLine() throws IOException
	{
		assertEquals("Hello", sisr.readln());
		assertEquals("World!", sisr.readln());
		assertEquals("How", sisr.readln());
		assertEquals("Are", sisr.readln());
		assertEquals("You?", sisr.readln());
	}
}