public class BubbleSortExample {

     public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8};

        System.out.println("Before Sorting:");
        printArray(arr);

        bubbleSort(arr);

         System.out.println("After Sorting:");
        printArray(arr);
     }

     public static void bubbleSort(int[] arr) {
        int n = arr.length;
        // Outer loop  total passes
        for (int i = 0; i < n - 1; i++) {
             // Inner loop  comparing adjacent elements
            for (int j = 0; j < n - 1 - i; j++) {
                // Swap if elements are in wrong order
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
             // print each pass
            System.out.println("After pass " + (i + 1) + ": ");
            printArray(arr);
     }
     }
    public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}