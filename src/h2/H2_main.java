package h2;

public class H2_main {

		private static long[] cache = new long[1001];

	    public static void main(String[] args) {
	        
	        
	    }

	   
	    public static void benchmark(int n) {
	        
	        long startA = System.nanoTime();
	        long resA = fibonacci(n);
	        long timeA = System.nanoTime() - startA;
	        System.out.println("Ergebnis (rekursiv): " + resA);
	        System.out.println("Elapsed nanoseconds (fibonacci): " + timeA);

	       
	        
	        cache = new long[1001]; 
	        long startB = System.nanoTime();
	        long resB = fibonacciCached(n);
	        long timeB = System.nanoTime() - startB;
	        System.out.println("Ergebnis (cached): " + resB);
	        System.out.println("Elapsed nanoseconds (fibonacciCached): " + timeB);

	       
	        long startC = System.nanoTime();
	        long resC = fibonacciIterative(n);
	        long timeC = System.nanoTime() - startC;
	        System.out.println("Ergebnis (iterativ): " + resC);
	        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + timeC);
	    }

	   
	    public static long fibonacci(int n) {
	       
	        if (n <= 0) return 0; 
	        if (n == 1 || n == 2) return 1;
	        
	        return fibonacci(n - 1) + fibonacci(n - 2);
	    }

	    
	    public static long fibonacciCached(int n) {
	        if (n <= 0) return 0;
	        
	        
	        if (n >= cache.length) {
	           
	            return fibonacci(n); 
	        }

	        
	        if (cache[n] != 0) {
	            return cache[n];
	        }

	       
	        if (n == 1 || n == 2) {
	            cache[n] = 1;
	        } else {
	            cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
	        }

	        return cache[n];
	    }

	   
	    public static long fibonacciIterative(int n) {
	        if (n <= 0) return 0;
	        if (n == 1 || n == 2) return 1;

	        long prevPrev = 1; 
	        long prev = 1;     
	        long current = 0;

	        for (int i = 3; i <= n; i++) {
	            current = prev + prevPrev;
	            prevPrev = prev;
	            prev = current;
	        }
	        return current;

	}

}
