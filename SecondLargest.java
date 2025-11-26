public class SecondLargest {
    public static void main(String[] args) {

        int[] arr = {12, 7, 22, 5, 22, 15};   
        // Array of numbers. We want the second largest among these.

        int largest = Integer.MIN_VALUE;   
        // Start with the smallest possible integer so any number in the array can replace it.

        int second = Integer.MIN_VALUE;    
        // Same idea: start the second-largest tracker at the lowest possible value.

        for (int n : arr) {                 
            // Loop through each number 'n' in the array.

            if (n > largest) {              
                // If current number is bigger than the largest we have so far:

                second = largest;           
                // The old largest becomes second largest.

                largest = n;                
                // Update largest with the new bigger number.

            } else if (n > second && n != largest) {
                // If it's NOT bigger than the largest
                // but still bigger than the second largest
                // and not equal to the largest (to avoid duplicates)

                second = n;                 
                // Update second largest.
            }
        }

        System.out.println("Second Largest: " + second);
        // Print the final answer.
    }
}
