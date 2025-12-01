public class MissingNumber {

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5}; 
        int N = 5;   // total expected numbers

        int expectedSum = N * (N + 1) / 2;

        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing Number: " + missingNumber);
    }
}
