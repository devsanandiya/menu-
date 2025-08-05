package menu;

import java.util.ArrayList;

public class Stack {
	
	ArrayList<Integer> stack= new ArrayList<>(); 
	
	   public void insert(int value) {
		   stack.add(value);
	   }
	   
	   
	   public void delete() {
		    if(stack.isEmpty()) {
		    	System.out.println("stack is empty");
		    }else {
		    	int removed=stack.remove(stack.size() - 1);
		    	System.out.println("deleted from stack: "+removed);
		    	
		    }
	   }
	   
	   public void display() {
		   if (stack.isEmpty()) {
			   System.out.println("stack is empty");
		   }else {
			   System.out.println("stack (lifo): "+stack);
		   }
	   }
}
	
