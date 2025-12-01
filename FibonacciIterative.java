public class FibonacciIterative {

    public static void main(String[] args) {

        int N = 10;   // print first 10 numbers

        int a = 0, b = 1;

        System.out.print("Fibonacci Series: ");

        // If N >= 1, print the first element
        if (N >= 1) System.out.print(a + " ");

        // If N >= 2, print second element
        if (N >= 2) System.out.print(b + " ");

        // Loop to generate further numbers
        for (int i = 3; i <= N; i++) {
            int next = a + b;   // sum of previous two
            System.out.print(next + " ");
            
            a = b;     // move forward
            b = next;
        }
    }
}
