public class MoveZeros {
    public static void moveZeros(int[] nums) {
        int pos = 0; // Points to the position to place the next non-zero

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                // Swap only if needed
                int temp = nums[pos];
                nums[pos] = nums[i];
                nums[i] = temp;
                pos++;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        moveZeros(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
        // Output: 1 3 12 0 0
    }
}
