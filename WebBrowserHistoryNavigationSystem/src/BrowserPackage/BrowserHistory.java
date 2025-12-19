package BrowserPackage;

public class BrowserHistory {
	
	BrowserNode head, tail, current;
	
	public BrowserHistory()
	{
		head = tail = current = null;
	}
	
	public boolean isEmpty()
	{
		return head == null;
		
	}
	
	public void visitPage(URLPage page)
	{
		BrowserNode newNode = new BrowserNode(page);
		
		if(isEmpty())
		{
			head = tail = current = newNode;
		}
		
		//delete forward history after going backwards
		if(current.next != null)
		{
			current.next.prev = null;
			current.next = null;
			tail = current;
		}
		
		
		current.next = newNode;
		newNode.prev = current;
		
		current = newNode;
		tail = newNode;
		
		System.out.println("Visited: " + page);
		
	}
	
	
	public void moveBackward()
	{
		if(current == null)
		{
			System.out.println("No page is visited");
			return;
		}
		
		if(current.prev != null)
		{
			current = current.prev;
			
			System.out.println("Went back to " + current.page);
		}
		else
		{
			System.out.println("No previous page");
		}
		
	}
	
	public void moveForward()
	{
		if(current == null)
		{
			System.out.println("No page visited");
			return;
		}
		
		if(current.next != null)
		{
			current = current.next;
			System.out.println("Went forward to: " + current.page);
		}
		else
		{
			System.out.println("No next page");
		}
	}
	
	
	public void displayCurrentPage()
	{
		if(current != null)
		{
			System.out.println("Current page: " + current.page);
		}
		else
		{
			System.out.println("No page visited");
		}
	}
	
	public void displayBrowsingHistory()
	{
		if(isEmpty())
		{
			System.out.println("History is empty");
			return;
		}
		
		
		BrowserNode pointer = head;
		
		System.out.print("History: ");
		while(pointer != null)
		{
			if(pointer == current)
			{
				System.out.print("[ " + pointer.page + " ] ");
			}
			else
			{
				System.out.print(pointer.page);
			}
			
			pointer = pointer.next;
		}
	}

}
