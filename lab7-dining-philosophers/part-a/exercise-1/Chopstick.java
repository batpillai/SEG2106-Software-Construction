public class Chopstick {
	private int ID;
	private boolean free = true; // initially all chopsticks are free

	Chopstick(int ID) {
		this.ID = ID;
	}
	
	synchronized void take() {
		while (!free) {
			try {
				// Wait until the chopstick becomes free
				wait();
			} catch (InterruptedException e) {
				System.out.println("InterruptedException: " + e.getMessage());
			}
		}
		// Mark the chopstick as taken
		free = false;
	}
	
	synchronized void release() {
		// Mark the chopstick as free
		free = true;
		// Notify one waiting thread that the chopstick is now available
		notify();
	}
	    
	public int getID() {
	    return(ID);
	}
}