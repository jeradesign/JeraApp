package com.jera.app;

/**
 *	Abstract document window.
 *	This is an interface because it needs to work with Frame, 
 *	JFrame, and JInternalFrame.
 *
 *	@author John Brewer
 */

public interface DocWindow
{
	public boolean requestClose();

	public Document getDocument();
}