package com.jera.app;

import java.io.*;

import javax.swing.*;

public class BasicErrorHandler implements IErrorHandler
{
	public void handleError(Throwable t)
	{
		Object[] options = { "OK", "Details" };
		String message = t.toString();
		if (t instanceof CancelledException) {
			return;	// no dialog if user cancelled operation
		}
		else if (t instanceof FileNotFoundException) {
			message = "File not found: " + t.getMessage();
		}
		int result = JOptionPane.showOptionDialog(null,
			message,
			"Error",
			JOptionPane.DEFAULT_OPTION,
			JOptionPane.ERROR_MESSAGE,
			null,
			options,
			null);
		if (result == 1) {
			t.printStackTrace();
		}
	}
}