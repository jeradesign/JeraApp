package test.com.jera.io;

import java.io.*;

import junit.framework.*;

import com.jera.io.SocketOutputStreamWriter;

public class SocketOutputStreamWriter_test extends TestCase {
	public SocketOutputStreamWriter_test(String s)
	{
		super(s);
	}

	private ByteArrayOutputStream baos;
	private SocketOutputStreamWriter sosw;
	public void setUp()
	{
		baos = new ByteArrayOutputStream();
		sosw = new SocketOutputStreamWriter(baos);
	}
	
	public void test_write() throws IOException
	{
		sosw.write('a');
		sosw.flush();
		String s = baos.toString(0);
		baos.reset();
		assertEquals("a", s);

		char[] charArray = { 'a', 'b', 'c', 'd' };
		sosw.write(charArray);
		sosw.flush();
		s = baos.toString(0);
		baos.reset();
		assertEquals("abcd", s);
	}
	
	public void test_writeLine() throws IOException
	{
		sosw.writeln("Hello");
		sosw.writeln("World");
		sosw.flush();
		String s = baos.toString(0);
		baos.reset();
		assertEquals("Hello\r\nWorld\r\n", s);
		
		sosw.write("Hello");
		sosw.writeln("World");
		s = baos.toString(0);
		baos.reset();
		assertEquals("HelloWorld\r\n", s);
	}
}