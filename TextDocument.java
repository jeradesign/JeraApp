import java.awt.*;
import java.io.*;
import java.util.Enumeration;

import com.sun.java.swing.*;
import com.sun.java.swing.event.*;
import com.sun.java.swing.text.*;

import com.jera.app.*;
import com.jera.util.SingletonEnumeration;

public class TextDocument extends DefaultStyledDocument implements com.jera.app.Document
{
	private TextDocWindow theWin;
	private boolean dirty = false;
	private Application theApp;
	private EditorKit theKit = new StyledEditorKit();
	
	public TextDocument(Application app)
	{
		theApp = app;
		addDocumentListener(new DocumentListener() {
			public void changedUpdate(DocumentEvent e) { dirty = true; }
			public void insertUpdate(DocumentEvent e) { dirty = true; }
			public void removeUpdate(DocumentEvent e) { dirty = true; }
		});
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
		try {
			FileWriter fw = new FileWriter("foo");
			theKit.write(fw, this,  0, getLength());
			fw.close();
			}
		catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Couldn't save file: " + e,
				"Error Saving File", JOptionPane.ERROR_MESSAGE);
		}
		catch (BadLocationException e) {
			JOptionPane.showMessageDialog(null, "Attempted to save from bad location in document.",
				"Error Saving File", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public void windowClosed(DocWindow w)
	{
		if (w == theWin)
			theWin = null;
		theApp.removeWindow(w);
	}
	
	public boolean isDirty()
	{
		return dirty;
	}
}