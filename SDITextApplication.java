import com.jera.app.*;

public class SDITextApplication extends SDIApplication
{
	public static void main(String[] args)
	{
		SDITextApplication myApp = new SDITextApplication();
		myApp.start();
	}
	
	public Document onNewDocument()
	{
		return new TextDocument(this);
	}
	
	public Document onOpenDocument()
	{
		return new TextDocument(this);
	}
}