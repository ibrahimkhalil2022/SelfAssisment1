package First;

public class problem2 {

	public static void main(String[] args) {
			int nValues = 50;
	        
	        outerLoop: // Label for the outer loop
	        for (int i = 2; i <= nValues; i++) {
	            // Calculate square root once for efficiency
	            int maxDivisor = (int) Math.sqrt(i);
	            
	            // Test divisors from 2 to square root of i
	            for (int j = 2; j <= maxDivisor; j++) {
	                if (i % j == 0) {
	                    // If divisible, continue to next number in outer loop
	                    continue outerLoop;
	                }
	            }
	            
	            // If we reach here, the number is prime
	             System.out.println(i);
	
		}
	
	}
}
