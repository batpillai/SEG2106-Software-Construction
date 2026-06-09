public class Chopstick {
	private int ID;
	private boolean free = true; // initially all chopsticks are free

	Chopstick(int ID) {
		this.ID = ID;
	}
	
	synchronized boolean take(long timeout) {
		long startTime = System.currentTimeMillis();
		long remaining = timeout;
		
		while (!free && remaining > 0) {
			try {
				// Wait until the chopstick becomes free or timeout expires
				wait(remaining);
				remaining = timeout - (System.currentTimeMillis() - startTime);
			} catch (InterruptedException e) {
				System.out.println("InterruptedException: " + e.getMessage());
			}
		}
		
		if (free) {
			// Mark the chopstick as taken
			free = false;
			return true;
		} else {
			return false; // Could not acquire the chopstick within timeout
		}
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