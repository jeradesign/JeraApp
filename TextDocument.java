import java.awt.*;
import java.util.Enumeration;

import com.sun.java.swing.*;

import com.jera.app.*;
import com.jera.util.SingletonEnumeration;

public class TextDocument extends com.sun.java.swing.text.DefaultStyledDocument implements Document
{
	private TextDocWindow theWin;
	private boolean dirty = false;
	private Application theApp;
	
	public TextDocument(Application app)
	{
		theApp = app;
	}
	
	public Enumeration getDocWindows()
	{
		return new SingletonEnumeration(theWin);
	}
	
	private void addDocWindow(DocWindow window)
	{
		if (theWin == null)
			theWin = (TextDocWindow) window;
		else
			throw new RuntimeException("Attempted to add second window to SDI Document");
	}
	
	public DocWindow newWindow()
	{
		TextDocWindow win;

		win = new TextDocWindow(this, "Text Document");
		win.show();
		addDocWindow(win);
		theApp.addWindow(win);
		return win;
	}
	
	public boolean closeWindow(DocWindow w)
	{
		System.out.println("in TextDocument.closeWindow");
		if (w == theWin && dirty) {
			System.out.println("in TextDocument.closeWindow");
                    String string1 = "Save";
                    String string2 = "Discard";
                    String string3 = "Cancel";
                    Object[] options = {string1, string2, string3};
                    switch (JOptionPane.showOptionDialog((Frame) w,
                                    "Save changes before closing?",
                                    "Save Changes?",
                                    JOptionPane.YES_NO_CANCEL_OPTION,
                                    JOptionPane.QUESTION_MESSAGE,
                                    null,
                                    options,
                                    string3)) {
			case JOptionPane.YES_OPTION:
				saveDocument();
				return true;
			case JOptionPane.NO_OPTION:
				return true;
			default:
				return false;
			}
		}
		return true;
	}
	
	public void saveDocument()
	{
		System.out.println("Saving document..... NOT!");
	}
	
	public void windowClosed(DocWindow w)
	{
		if (w == theWin)
			theWin = null;
		theApp.removeWindow(w);
	}
}