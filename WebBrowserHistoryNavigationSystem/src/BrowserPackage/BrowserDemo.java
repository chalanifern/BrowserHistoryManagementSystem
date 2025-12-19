package BrowserPackage;

import java.util.Scanner;


public class BrowserDemo {

	public static void main(String[] args)
	{
	   BrowserHistory browser = new BrowserHistory();
	   Scanner sc = new Scanner(System.in);
			
	   int choice;
			
	   do
	   {
		  System.out.println("===== Browser History Menu ===== ");
		  System.out.println("1. Visit new page");
		  System.out.println("2. Go back");
		  System.out.println("3. Go front");
		  System.out.println("4. Display current page");
		  System.out.println("5. Display Browser History");
		  System.out.println("6. Exit");
				
		  System.out.print("Enter your choice: ");
				
		  choice = sc.nextInt();
		  sc.nextLine();
				
		  switch(choice)
		  {
		   case 1:
				System.out.println("Enter page tite:");
				String title = sc.nextLine();
					
				System.out.println("Enter URL: ");
				String url = sc.nextLine();
					
			    browser.visitPage(new URLPage(title, url));
				break;
					
			case 2:
				browser.moveBackward();
				break;
				
			case 3:
				browser.moveForward();
				break;
				
			case 4:
				browser.displayCurrentPage();
				break;
				
			case 5:
				browser.displayBrowsingHistory();
				break;
				
			case 6:
				System.out.println("Exiting Browser History");
				break;
				
			default:
				System.out.println("Invalid choice. Try Again");
				
			}
		  }while(choice != 6);
			  
			sc.close();
		}
}
