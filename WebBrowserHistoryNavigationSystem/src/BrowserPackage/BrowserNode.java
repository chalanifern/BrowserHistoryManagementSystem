package BrowserPackage;

public class BrowserNode {
	URLPage page;
	BrowserNode prev;
	BrowserNode next;
	
	public BrowserNode(URLPage page)
	{
		this.page = page;
		prev = null;
		next = null;
	}

}
