package hw2;

public class Exercise6 {
    
    // Iterative version of tailFib using a while loop
    public static int tailFib(int n, int a, int b) {
        while (n > 0) {
            int temp = a + b;
            a = b;
            b = temp;
            n = n - 1;
        }
        return a;
    }

    // Iterative version of fib that calls the loop
    public static int fib(int n) {
        return tailFib(n, 0, 1);
    }
}