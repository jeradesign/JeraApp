package com.jera.app;

import java.util.Enumeration;

public interface Document
{
	public Enumeration getDocWindows();
	public DocWindow newWindow();
	public boolean closeWindow(DocWindow w);
	public void windowClosed(DocWindow w);
	public void saveDocument();
	public boolean isDirty();
}