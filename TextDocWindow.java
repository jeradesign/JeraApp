import java.awt.*;

import com.jera.app.*;

public class TextDocWindow extends DocJFrame
{
	TextDocument theDocument;
	
	public TextDocWindow(Document doc, String title)
	{
		super(doc, title);
		theDocument = (TextDocument) doc;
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