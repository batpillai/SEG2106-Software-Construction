public class Philosopher extends Thread {
	private GraphicTable table;
	private Chopstick left;
	private Chopstick right;
	private int ID;
	final int timeThink_max = 5000;
	final int timeNextFork = 100;
	final int timeEat_max = 5000;
	final int TIMEOUT = 1000; // Wait 1000ms for a chopstick before giving up
	
	Philosopher(int ID, GraphicTable table, Chopstick left, Chopstick right) {
		this.ID = ID;
		this.table = table;
		this.left = left;
		this.right = right;
		setName("Philosopher "+ID);
	}
	
	public void run() {
		while(true){
			
			// Tell the table GUI that I am thinking
			table.isThinking(ID);
			// Print to console that I am thinking
			System.out.println(getName()+" thinks");
			
			// Let the thread sleep (in order to simulate thinking time)
			try {
				sleep((long)(Math.random()*timeThink_max));
			} catch(InterruptedException e) {
				System.out.println(e);
			}
			
			// Done with thinking
			System.out.println(getName()+" finished thinking"); 
			 
			// and now I am hungry!
			System.out.println(getName()+" is hungry"); 
			// Tell the GUI I am hungry...
			table.isHungry(ID);
			
			boolean hasLeftChopstick = false;
			boolean hasRightChopstick = false;
			
			// Let's try to get the left chopstick with timeout
			System.out.println(getName()+" wants left chopstick");
			hasLeftChopstick = left.take(TIMEOUT);
			
			if (hasLeftChopstick) {
				// Tell the GUI that I took the left chopstick
				table.takeChopstick(ID, left.getID());
				System.out.println(getName()+" got left chopstick");
				
				// I'll wait a bit before I try to get the next chopstick (it's philosopher's etiquette)
				try {
					sleep(timeNextFork);
				} catch(InterruptedException e) {
					System.out.println(e);
				} 
				
				// Try to get right chopstick with timeout
				System.out.println(getName()+" wants right chopstick");
				hasRightChopstick = right.take(TIMEOUT);
				
				if (hasRightChopstick) {
					// Got it!
					table.takeChopstick(ID, right.getID());
					System.out.println(getName()+" got right chopstick");
					
					// Sweet taste of steamed rice....
					System.out.println(getName()+" eats"); 
					try {
						sleep((long)(Math.random()*timeEat_max));
					} catch(InterruptedException e) {
						System.out.println(e);
					}
					
					// Ok, I am really full now
					System.out.println(getName()+" finished eating"); 
				} else {
					// Couldn't get right chopstick, so give up left one
					System.out.println(getName()+" couldn't get right chopstick, giving up");
				}
			} else {
				System.out.println(getName()+" couldn't get left chopstick, giving up");
			}
			
			// Release chopsticks if we have them
			if (hasLeftChopstick) {
				table.releaseChopstick(ID, left.getID());
				left.release();
				System.out.println(getName()+" released left chopstick");
			}
			
			if (hasRightChopstick) {
				table.releaseChopstick(ID, right.getID());
				right.release();
				System.out.println(getName()+" released right chopstick");
			}
		}
	}
}