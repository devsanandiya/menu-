package menu;

import java.util.ArrayList;

public class queue {
	ArrayList<Integer> queue= new ArrayList<>();
	
	    public void insert(int value) {
	    	queue.add(value);
	    	System.out.println("inserted value in fifo: "+value);
	    }
	    
	    public void delete() {
	    	if(queue.isEmpty()) {
	    		System.out.println("queue is  empty");
	    	}else {
	    		int removed= queue.remove(0);
	    		System.out.println("deleted from fifo: "+removed);
	    	} 		
	    }
	    
	    public void display() {
	    	if(queue.isEmpty()) {
	    		System.out.println("queue is emopty");
	    	}else {
	    		System.out.println("queue(fifo): "+queue);
	    	}
	    }
 
}
