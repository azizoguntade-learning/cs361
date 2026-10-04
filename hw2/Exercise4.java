package hw2;

public class Exercise4 {
    public static int fact(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial does not accept negative numbers.");
        }
        if (n == 0) return 1;
        return n * fact(n - 1);
    }

    public static int fib(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci does not accept negative numbers.");
        }
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        // Testing negative numbers to trigger the exception
        try {
            System.out.println("Testing fact(-5)...");
            fact(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught successfully: " + e.getMessage());
        }

        // Testing a large integer to observe 32-bit integer overflow
        System.out.println("\nTesting fact(100)...");
        System.out.println("Result: " + fact(100));
        
        // Note: Running fib(100) is omitted from the test sequence here because its exponential time complexity will cause the program to hang.
    }
}