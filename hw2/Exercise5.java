package hw2;

public class Exercise5 {
    // Function that only returns the first parameter
    public static int testEvaluation(int a, int b) {
        return a;
    }

    public static void main(String[] args) {
        // Passing a division by zero to test if Java evaluates it immediately
        testEvaluation(1, 1 / 0); 
    }
}