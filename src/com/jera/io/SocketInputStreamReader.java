package com.jera.io;

import java.io.*;

public class SocketInputStreamReader extends Reader
{
	private InputStream is;
	private boolean newlineFlag = false;
	
	public SocketInputStreamReader(InputStream anIs)
	{
		super();
		is = anIs;
	}
	
	/** WARNING: Not Thread-safe */
	public void close() throws IOException
	{
		if (is != null) {
			is.close();
			is = null;
		}
		else {
			throw new IOException("Already closed");
		}
	}
	
	public int read(char cbuf[], int off, int len) throws IOException
	{
		if (is == null) {
			throw new IOException("Already closed");
		}
		
		int charsRead = 0;
		
		while (len > 0) {
			int c = is.read();
			if (c == -1) {
				break;
			}
			cbuf[off++] = (char) c;
			len--;
			charsRead++;
		}
		
		return charsRead;
	}
	
	public int read() throws IOException
	{
		return is.read(); // 0..255 or -1 for EOF
	}

	public String readln() throws IOException
	{
		StringBuffer sb = new StringBuffer();
		readln(sb);
		return sb.toString();
	}
	
	public void readln(StringBuffer sb) throws IOException
	{
		int c = read();
		if (c == -1) {
			return;
		}
		else if (newlineFlag && (c == '\n' || c == '\r')) {
			// swallow char
		}
		else {
			sb.append((char) c);
		}
		
		newlineFlag = false;
		
		while (true) {
			c = read();
			if (c == -1) {
				return;
			}
			else if (c == '\n' || c == '\r') {
				newlineFlag = true;
				return;
			}
			else {
				sb.append((char) c);
			}
		}
	}
}