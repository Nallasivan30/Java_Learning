public class RemoveDuplicates {
    public static void main(String[] args) {

        char[] arr = {'a', 'b', 'a', 'c', 'b', 'd', 'a'};
        boolean[] seen =new boolean[128];
        // For ASCII characters (0 to127)
        // false = not seen, true = seen
        System.out.print("Result: ");

        for (char ch : arr) {          
            // Loop through each character
            if(!seen[ch]){
                                // If character not seen yet

                System.out.print(ch + " "); 
                // Print it (unique)

                seen[ch] = true;        
                // Mark as seen

            }
    }
}

}