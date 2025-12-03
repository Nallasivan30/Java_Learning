import java.util.Scanner;

public class PrimeCheckEfficient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isPrime(n)) {
            System.out.println(n + " is a Prime Number");
        } else {
            System.out.println(n + " is NOT a Prime Number");
        }
    }
    public static boolean isPrime(int n) {
        // 1 is not prime
        if (n <= 1) {
            return false;
        }

        // 2 and 3 are prime
        if (n == 2 || n == 3) {
            return true;
        }

        // even numbers greater than 2 are not prime
        if (n % 2 == 0) {
            return false;
        }

        // check divisors from 3 to n, skipping even numbers
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;  // found a divisor
            }
        }
        return true;  // no divisors found
    }
}