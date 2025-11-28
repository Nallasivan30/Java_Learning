public class RotateArray {

    // ---------------------------
    // RIGHT ROTATE by k positions
    // ---------------------------
    public static void rightRotate(int[] arr, int k) {
        int n = arr.length;

        // Handle k > n
        k = k % n;

        // Step 1: Reverse whole array
        reverse(arr, 0, n - 1);

        // Step 2: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 3: Reverse remaining elements
        reverse(arr, k, n - 1);
    }

    // --------------------------
    // LEFT ROTATE by k positions
    // --------------------------
    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;

        // Handle k > n
        k = k % n;

        // Step 1: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 2: Reverse remaining (n - k) elements
        reverse(arr, k, n - 1);

        // Step 3: Reverse entire array
        reverse(arr, 0, n - 1);
    }

    // ----------------------------------------------------
    // Helper: reverse array elements from index l to r
    // ----------------------------------------------------
    private static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }

    // ----------------------------------------------------
    // Main: Test both right and left rotation
    // ----------------------------------------------------
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7};

        int k = 3;

        // RIGHT ROTATION
        rightRotate(arr1, k);
        System.out.print("Right Rotated Array: ");
        for (int num : arr1) System.out.print(num + " ");
        System.out.println();

        // LEFT ROTATION
        leftRotate(arr2, k);
        System.out.print("Left Rotated Array:  ");
        for (int num : arr2) System.out.print(num + " ");
    }
}
