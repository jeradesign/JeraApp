package com.jera.debug;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

import com.jera.awt.YesNoDialog;
import com.jera.io.*;

public class Console
{
	protected static Console theConsole = null;
	public static void setupConsole(String dumpFilePrefix, Font font) {
		setupConsole(dumpFilePrefix);
		theConsole.setFont(font);
	}
	public static void setupConsole(String dumpFilePrefix)
	{
		try {
			if (theConsole == null) {
				theConsole = new Console(dumpFilePrefix);
				System.setOut(theConsole.getPrintStream());
				System.setErr(theConsole.getPrintStream());
	//			System.setIn( TODO: add input support );
			}			 
		}
		catch (IOException e) {
			throw new RuntimeException(e.toString());
		}
	}
	
	protected Frame theFrame;
	protected TextArea theTextArea;
	protected OutputStream outFileStream;
	protected OutputStream outConsoleStream;
	protected PrintStream outPrintStream;
	protected Font theFont;
	protected String consoleFileName;

	public void setFont(Font newFont) {
		if (theFrame == null) {
			theFont = newFont;
		}
		else {
			theTextArea.setFont(newFont);
		}
	}
	public class ConsoleOutputStream extends OutputStream
	{
		public void write(int b)
		{
			lazyCreateFrame();
			theTextArea.append(String.valueOf((char) b));
		}
		
		public void write(byte[] b, int offset, int length)
		{
			lazyCreateFrame();
			theTextArea.append(new String(b, offset, length));
		}		
	}

	public class LazyPrintStream extends PrintStream {
		private PrintStream realPrintStream;

		public LazyPrintStream() {
			super(new NullOutputStream());
		}
		public void write(int i) {
			lazyCreatePrintStream();
			realPrintStream.write(i);
		}

		public void write(byte[] b, int offset, int length)
		{
			lazyCreatePrintStream();
			realPrintStream.write(b, offset, length);
		}

		private void lazyCreatePrintStream() {
			if (realPrintStream != null) {
				return;
			}
			outConsoleStream = new ConsoleOutputStream();
			try {
				outFileStream = new FileOutputStream(consoleFileName);
			}
			catch (IOException ioe) {
				realPrintStream = new PrintStream(outConsoleStream);
				realPrintStream.println("Could not create file " + consoleFileName
						+ " in directory " + System.getProperty("user.dir"));
				ioe.printStackTrace(realPrintStream);
				return;
			}
			SplitterOutputStream sos =
				new SplitterOutputStream(outFileStream, outConsoleStream);
			realPrintStream = new PrintStream(sos);
		}
	}
	private final void lazyCreateFrame()
	{
		if (theFrame == null) {
			theFrame = new Frame(windowName + " Console");
			theFrame.setSize(512,400);
			theTextArea = new TextArea();
			if (theFont != null) {
				theTextArea.setFont(theFont);
			}
			theFrame.add(theTextArea, "Center");
			theFrame.addWindowListener(new WindowAdapter() {
				public void windowClosing(WindowEvent e) {
					try {
						YesNoDialog ynd =
								new YesNoDialog(theFrame,
										"Force quit? (Changes will be lost!)", true);
						ynd.show();
						if (ynd.getResult())
							System.exit(0);
					}
					catch (Throwable t) { // fails when CodeWarrior rewrites JAR
						System.exit(0);
					}
				}
			});
			theFrame.show();
		}
	}

	public PrintStream getPrintStream()
	{
		return outPrintStream;
	}
	
	public String windowName;
	
	public Console(String dumpFilePrefix) throws IOException
	{
		windowName = dumpFilePrefix;
		consoleFileName = dumpFilePrefix + "Console.txt";
		outPrintStream = new LazyPrintStream();
	}
}