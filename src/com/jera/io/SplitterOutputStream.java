package com.jera.io;

import java.io.*;
import java.util.Vector;

public class SplitterOutputStream extends OutputStream
{
	private OutputStream stream1;
	private OutputStream stream2;
	
	public SplitterOutputStream(OutputStream stream1, OutputStream stream2)
	{
		this.stream1 = stream1;
		this.stream2 = stream2;
	}
	
	public void write(int b) throws IOException
	{
		stream1.write(b);
		stream2.write(b);
	}
	
	public void write(byte b[], int off, int len) throws IOException
	{
		stream1.write(b, off, len);
		stream2.write(b, off, len);
	}
	
	public void flush() throws IOException
	{
		stream1.flush();
		stream2.flush();
	}
}