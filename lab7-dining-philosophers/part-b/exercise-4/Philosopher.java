public class Philosopher extends Thread {
	private GraphicTable table;
	private Chopstick left;
	private Chopstick right;
	private int ID;
	final int timeThink_max = 5000;
	final int timeNextFork = 100;
	final int timeEat_max = 5000;
	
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
			
			// Odd philosophers take left chopstick first, even philosophers take right chopstick first
			Chopstick firstChopstick, secondChopstick;
			String firstChopstickName, secondChopstickName;
			
			if (ID % 2 == 1) { // Odd ID
				firstChopstick = left;
				secondChopstick = right;
				firstChopstickName = "left";
				secondChopstickName = "right";
			} else { // Even ID
				firstChopstick = right;
				secondChopstick = left;
				firstChopstickName = "right";
				secondChopstickName = "left";
			}
			
			// Let's try to get the first chopstick
			System.out.println(getName()+" wants " + firstChopstickName + " chopstick");
			firstChopstick.take();
			
			// Tell the GUI that I took the first chopstick
			table.takeChopstick(ID, firstChopstick.getID());
			System.out.println(getName()+" got " + firstChopstickName + " chopstick");
			
			// I'll wait a bit before I try to get the next chopstick (it's philosopher's etiquette)
			try {
				sleep(timeNextFork);
			} catch(InterruptedException e) {
				System.out.println(e);
			} 
			
			// Ok, enough etiquette nonesense, now I need my second chopstick
			System.out.println(getName()+" wants " + secondChopstickName + " chopstick");
			secondChopstick.take();

			// Got it!
			table.takeChopstick(ID, secondChopstick.getID());
			System.out.println(getName()+" got " + secondChopstickName + " chopstick");
			
			// Sweet taste of steamed rice....
			System.out.println(getName()+" eats"); 
			try {
				sleep((long)(Math.random()*timeEat_max));
			} catch(InterruptedException e) {
				System.out.println(e);
			}
			
			// Ok, I am really full now
			System.out.println(getName()+" finished eating"); 
			
			// Release the chopsticks in the reverse order they were acquired
			// Release the second chopstick first
			table.releaseChopstick(ID, secondChopstick.getID());
			secondChopstick.release();
			System.out.println(getName()+" released " + secondChopstickName + " chopstick");

			// Release the first chopstick
			table.releaseChopstick(ID, firstChopstick.getID());
			firstChopstick.release();
			System.out.println(getName()+" released " + firstChopstickName + " chopstick");
		}
	}
}