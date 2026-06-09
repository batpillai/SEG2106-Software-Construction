import java.util.Scanner;

 
public class Main {
	
	


	public static void main(String[] args) {
		
	       
		    int n = 0; 
	        try (Scanner s=new Scanner(System.in)) {
	        	while (true){
	        		System.out.println("Enter the number of Queens :");
	        		n = s.nextInt();
	        		if ( n == 2 || n ==3) {
	        			System.out.println("No Solution possible for "+ n +" Queens. Please enter another number");
	        		}
	        		else
	        			break;
	        	}
	        }
	        long timestamp1 = System.currentTimeMillis();
	        
	        System.out.println("Solution to "+ n +" queens using hill climbing search:");

            final int THREAD_COUNT = 4; 
            ThreadGroup group = new ThreadGroup("HC_Threads");
			HillClimbingSearch[] searches = new HillClimbingSearch[THREAD_COUNT];
            Thread[] threads = new Thread[THREAD_COUNT];

            for (int i = 0; i < THREAD_COUNT; i++) {
				searches[i] = new HillClimbingSearch(n, group);
                threads[i] = new Thread(group, searches[i]);
                threads[i].start();
            }

            try {
                for (Thread t : threads){
					t.join();
				}
            } catch(InterruptedException e){
            }
	        
            for (HillClimbingSearch search : searches) {
				if (search.getFinalSolution() != null) {
					search.printState(search.getFinalSolution());
					break;
				}
        	}

	        // HillClimbingSearch hcs = new HillClimbingSearch(n, group);
	        
	        // hcs.runSearch();
	        
	        // if (hcs.getFinalSolution() != null)
	        // 	hcs.printState(hcs.getFinalSolution());
	        
	        
	        
	        //Printing the solution
	        long timestamp2 = System.currentTimeMillis();
			
			long timeDiff = timestamp2 - timestamp1;
			System.out.println("Execution Time: "+timeDiff+" ms");
	        
	       
	    }
}