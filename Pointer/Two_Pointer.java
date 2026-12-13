package Pointer;

public class Two_Pointer {
    public static void main(String[] args) {
        /** Two pointer */

        // int[] arr = { 10, 20, 30, 40, 50 };
        // int left = 0;
        // int right = arr.length - 1;
        // while (left < right) {
        // int temp = arr[left];
        // arr[left] = arr[right];
        // arr[right] = temp;
        // left++;
        // right--;
        // }
        // for (int i = 0; i < arr.length; i++) {
        // System.out.println(arr[i]);
        // }

        /* Sum of two pointer */
        int[] arr = { 2, 3, 5, 7, 9 };
        int target = 12;

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                // Pair found
                System.out.println(arr[left] + " + " + arr[right] + " = " + target);
                break;

            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

    }
}
