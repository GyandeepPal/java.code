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
        // int[] arr = { 2, 3, 5, 7, 9 };
        // int target = 12;

        // int left = 0;
        // int right = arr.length - 1;

        // while (left < right) {
        // int sum = arr[left] + arr[right];

        // if (sum == target) {
        // // Pair found
        // System.out.println(arr[left] + " + " + arr[right] + " = " + target);
        // break;

        // } else if (sum < target) {
        // // move from left
        // left++;
        // } else {
        // // move from right
        // right--;
        // }
        // }

        /* Remove Duplicates from Sorted Array */
        // int[] arr = { 1, 1, 2, 2, 3, 3, 4, 5, 5 };

        // for (int i = 0; i < arr.length; i++) {
        // boolean Duplicates = false;

        // for (int j = 0; j < i; j++) {
        // if (arr[i] == arr[j]) {

        // Duplicates = true;
        // break;
        // }
        // }

        // if (!Duplicates) {
        // System.out.println(arr[i]);
        // }
        // }

        // int[] arr = { 1, 1, 2, 2, 3, 3, 4, 5, 5 };

        // int i = 0;

        // for (int j = 1; j < arr.length; j++) {

        // if (arr[i] != arr[j]) {
        // i++;
        // arr[i] = arr[j];
        // }
        // }
        // System.out.println(i);

        /* Move All Zeros to End */
        // int[] arr = { 0, 1, 0, 3, 12 };
        // for (int i = 0; i < arr.length; i++) {

        // for (int j = 0; j < i; j++) {
        // if (arr[i] == 0) {
        // System.out.println(arr[i]);
        // }
        // }

        // }

        /* Move All Zeros to End */
        // int[] arr = { 0, 1, 0, 3, 12 };
        // int i = 0;

        // for (int j = 0; j < arr.length; j++) {
        // if (arr[j] != 0) {
        // arr[i] = arr[j];
        // i++;
        // }
        // }
        // while (i < arr.length) {
        // arr[i] = 0;
        // i++;
        // }
        // for (int k = 0; k < arr.length; k++) {
        // System.out.print(arr[k] + " ");
        // }

        /* Remove Element from Array */

        // int[] arr = { 3, 2, 2, 3, 4, 2, 5 };
        // int val = 2;
        // int i = 0;
        // for (int j = 0; j < arr.length; j++) {
        // if (arr[j] != val) {
        // // tumhara code
        // arr[i] = arr[j];
        // i++;
        // }
        // }
        // for (int j = 0; j < i; j++) {
        // System.out.println(arr[j]);
        // }

        /* Move Negative Numbers to One Side */

        // int[] arr = { 2, -4, 5, -1, 3, -7 };

        // int left = 0;
        // int right = arr.length - 1;

        // while (left < right) {

        // if (arr[left] < 0) {
        // left++;
        // } else if (arr[right] >= 0) {
        // right--;
        // } else {
        // int temp = arr[left];
        // arr[left] = arr[right];
        // arr[right] = temp;

        // left++;
        // right--;
        // }
        // }

        // // Print array
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        // int x = 5;
        // int v = ++x;
        // System.out.println(x);
        // System.out.println(v);

        // int x = 5;
        // int v = x++ + ++x;

        // System.out.println(x);
        // System.out.println(v);

        // int x = 5;
        // int y = x++ + ++x + x++;

        // System.out.println(x);
        // System.out.println(y);

        // int x =3;
        // int y = x++ + ++x + x++;
        // System.out.println(x);
        // System.out.println(y);

        /* Sort Array of 0s, 1s and 2s */
        int[] arr = { 2, 0, 1, 2, 1, 0 };
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;

                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;

            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+" ");
        }
    }

}