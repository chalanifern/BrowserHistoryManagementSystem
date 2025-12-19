package BrowserPackage;

public class URLPage {
	String title;
	String url;
	
	public URLPage(String title, String url)
	{
		this.title = title;
		this.url = url;
	}
	
	public String getTitle()
	{
		return title;
	}
	
	public String getURL()
	{
		return url;
	}
	
	public String toString()
	{
		return title + " (" + url + " )";
	}

}
