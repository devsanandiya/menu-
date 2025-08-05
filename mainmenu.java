package menu;

import java.util.Scanner;

public class mainmenu {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Stack stack= new Stack();
		queue queue= new queue();
		
		int firstchoice;
		int subchoice;
		do {
		System.out.println("choice menu");
		System.out.println("1.stack(LIFO)");
		System.out.println("2.queue(FIFO)");
		System.out.print("Enter your firstchoice: ");
		firstchoice=sc.nextInt();
		
	
		switch(firstchoice) {
		case 1:

		if (firstchoice==1) {
			
			do {
			System.out.println("1.insert value");
			System.out.println("2.delete value");
			System.out.println("3.display value");
			System.out.print("enter your subchoice:");
			subchoice=sc.nextInt();
	
			if (subchoice==1) {
				System.out.print("insert your value:");
				int value= sc.nextInt();
				stack.insert(value);
				
		     }else if (subchoice==2) {
		    	 stack.delete();
             }else if (subchoice==3) {
            	 stack.display();
             }	
			}while(subchoice!=4);
		}
			
	
			case 2:
		
		if (firstchoice==2) {
			do {
				System.out.println("1.insert value");
				System.out.println("2.delete value");
				System.out.print("3.display value");
				subchoice=sc.nextInt();
				
				if (subchoice==1) {
					System.out.print("insert value: ");
					int value=sc.nextInt();
					queue.insert(value);

				}else if (subchoice==2) {
					queue.delete();
					
				}else if (subchoice==3) {
					queue.display();
				}

			}while(subchoice!=4);
			
		 }
       }
     }while(firstchoice!=2);
   }
 }
