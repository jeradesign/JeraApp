package com.jera.io;

import java.io.*;

public class SocketOutputStreamWriter extends Writer
{
	private OutputStream os;
	
	public SocketOutputStreamWriter(OutputStream anOs)
	{
		super();
		os = anOs;
	}
	
	public void flush() throws IOException
	{
		if (os == null) {
			throw new IOException("Already closed");
		}
		else {
			os.flush();
		}
	}
	
	public void close() throws IOException
	{
		if (os != null) {
			os.flush();
			os.close();
			os = null;
		}
	}
	
	public void write(char cbuf[], int off, int len) throws IOException
	{
		if (os == null) {
			throw new IOException("Already closed");
		}
		
		while (len > 0) {
			int c = cbuf[off++];
			os.write(c);
			len--;
		}
	}
	
	public void write(int c) throws IOException
	{
		os.write(c);
	}
	
	public void writeln(String s) throws IOException
	{
		write(s);
		writeln();
	}
	
	public void writeln() throws IOException
	{
		write('\r');
		write('\n');
	}
}