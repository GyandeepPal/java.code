// package Array;

// class shoring {
//     public static void printArray(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//     }

//     public static void main(String[] args) {
//         int arr[] = { 10, 20, 30, 40, 50, 60 };
//         for (int i = 0; i < arr.length - 1; i++) {
//             for (int j = 0; j < arr.length - i - 1; j++) {
//                 if (arr[j]>arr[j+1]) {
//                     int temp =arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
//             }
//         }
//         printArray(arr);
//     }
// }

/* Rewers order */

// package Array;

// class shoring {
//     public static void printArray(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//     }

//     public static void main(String[] args) {
//          int arr[] = { 10, 20, 30, 40, 50, 60 };
//         for (int i = 0; i < arr.length - 1; i++) {
//             for (int j = 0; j < arr.length - i - 1; j++) {
//                 if (arr[j]<arr[j+1]) {
//                     int temp =arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
//             }
//         }
//         printArray(arr);
//     }
// }

/*desending order */

package Array;

class shoring {
    // public static void printArray(int arr[]) {
    // for (int i = 0; i < arr.length; i++) {
    // System.out.print(arr[i] + " ");
    // }
    // }

    public static void main(String[] args) {
        // int arr[] = {40, 10, 50, 20, 30};
        // for (int i = 0; i < arr.length - 1; i++) {
        // for (int j = 0; j < arr.length - i - 1; j++) {
        // if (arr[j]<arr[j+1]) {
        // int temp =arr[j];
        // arr[j]=arr[j+1];
        // arr[j+1]=temp;
        // }
        // }
        // }
        // printArray(arr);

        int a = 12;
        int b = 0;
       
        if (b != 0) {
            int result = a / b;
            System.out.println(result);
        } else {
            System.out.println("Cannot divide by zero");
        }
    }
}