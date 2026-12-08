package arrayRotation;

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

        int arr[] = { 1, 2, 3, 5 };
        int temp = arr[arr.length - 1];

       for (int i = arr.length - 1; i > 0; i--){
            arr[i] = arr[i - 1];
        }
       arr[0] = temp;
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}