import java.awt.*;
import com.sun.java.swing.*;

import com.jera.app.*;

public class TextDocWindow extends DocJFrame
{
	TextDocument theDocument;
	JScrollPane theScrollPane;
	JTextPane theEditorPane;
	public TextDocWindow(TextDocument doc, String title)
	{
		super(doc, title);
		theDocument = doc;
		this.setSize(640, 480);
		theEditorPane = new JTextPane(doc);
		theScrollPane = new JScrollPane(theEditorPane);
		theEditorPane.insertComponent(new JButton("Hello"));
		this.getContentPane().add(theScrollPane);
	}
	
	public boolean requestSave()
	{
		return true;
	}

	public Document getDocument()
	{
		return theDocument;
	}
}