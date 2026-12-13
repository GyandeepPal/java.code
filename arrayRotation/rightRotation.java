package arrayRotation;

// import java.util.Arrays;

// import javax.naming.directory.SearchControls;

// import Array.index;

public class rightRotation {
    public static void main(String[] args) {
        // int arr[] = { 1, 2, 3, 4, 5, 3, 5, 4, 2 };
        // float k = 5;

        // for (int j = 0; j < k; j++) {

        // int temp = arr[arr.length - 1];

        // for (int i = arr.length - 1; i > 0; i--) {

        // arr[i] = arr[i - 1];

        // }

        // arr[0] = temp;

        // }
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        // int arr[] = { 1, 2, 3, 5 };
        // int temp = arr[arr.length - 1];

        // for (int i = arr.length - 1; i > 0; i--){
        // arr[i] = arr[i - 1];
        // }
        // arr[0] = temp;
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        // int[] arr = { 0, 1, 0, 3, 12 };
        // int k = 0;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] != 0) {
        // arr[k] = arr[i];
        // k++;
        // }
        // }
        // while (k < arr.length) {
        // arr[k] = 0;
        // k++;
        // }
        // System.out.println(Arrays.toString(arr));

        /** Second largest */
        // int[] array = { 10, 25, 8, 40, 30 };
        // int largest = Integer.MIN_VALUE;
        // int SecondLargest = Integer.MIN_VALUE;

        // for (int index = 0; index < array.length; index++) {
        // if (array[index] > largest) {
        // SecondLargest = largest;
        // largest = array[index];
        // } else if (array[index] < largest && array[index] > SecondLargest) {
        // SecondLargest=array[index];
        // }
        // }
        // System.out.println("largest: "+largest);
        // System.out.println("SecondLargest: "+SecondLargest);

        // int[] array = { 10, 25, 8, 40, 30, 50, 45 };
        // int largest = Integer.MIN_VALUE;
        // int secondLargest = Integer.MIN_VALUE;
        // int thirdLargest = Integer.MIN_VALUE;

        // for (int index = 0; index < array.length; index++) {
        // if (array[index] > largest) {
        // thirdLargest = secondLargest;
        // secondLargest = largest;
        // largest = array[index];
        // } else if (array[index] < largest && array[index] > secondLargest) {

        // thirdLargest = secondLargest;
        // secondLargest = array[index];

        // } else if (array[index] < largest && array[index] > thirdLargest) {

        // thirdLargest = array[index];

        // }
        // }
        // System.out.println("largest: " + largest);
        // System.out.println("secondLargest: " + secondLargest);
        // System.out.println("thirdLargest: " + thirdLargest);

        /** Distinct elements */

        // int[] arr = { 20, 15, 20, 10, 15, 5 };

        // for (int i = 0; i < arr.length; i++) {
        // boolean duplicate = false;

        // for (int j = 0; j < i; j++) {
        // if (arr[i] == arr[j]) {
        // duplicate = true;
        // break;
        // }

        // }
        // if (!duplicate) {
        // System.out.println(arr[i]);
        // }
        // }

        int[] arr = { 20, 15, 20, 10, 15, 5 };
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            boolean duplicate = false;
            if (arr[i]>largest) {
                largest=arr[i];
            }
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                System.out.println(arr[i] + " ");
            }
        }
        System.out.println("largest: "+largest);

    }
}