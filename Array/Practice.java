package Array;

public class Practice {
    public static void main(String[] args) {

        {
            /* first occurrence */}

        // int[] arr = {4, 7, 2, 9, 7, 1};
        // int target = 7;
        // for(int i=0; i<arr.length; i++){
        // if(arr[i]==target){
        // System.out.println(i);

        // break;
        // }
        // }

        {
            /* last occurrence */}

        // int[] arr = {3, 5, 3, 8, 2, 3, 9};
        // int ans = -1;
        // int target = 3;
        // for(int i =0; i<arr.length; i++){
        // if(arr[i]==target){
        // ans = i;
        // }
        // }
        // System.out.println(ans);

        {
            /* last occurrence */}

        // int[] arr = { 3, 5, 3, 8, 2, 3, 9 };
        // int target = 3;
        // int count =0;
        // for(int i=0; i<arr.length; i++){
        // if(arr[i]==target){
        // count++;
        // }
        // }
        // System.out.println(count);

        {
            /* last occurrence */}

        // int[] arr = { 4, 7, 2, 7, 9, 7, 1 };
        // int target = 7;
        // int first = -1;
        // int last = -1;
        // for (int i = 0; i < arr.length; i++) {

        // if (arr[i] == target) {

        // if (first == -1) {
        // first = i;
        // }

        // last = i;
        // }
        // }
        // System.out.println("First = " + first);
        // System.out.println("Last = " + last);

        {
            /* first aur last occurrence ke beech kitne elements */}

        // int[] arr = { 2, 5, 3, 5, 8, 5, 9 };
        // int first = 1;
        // int last = 5;
        // int gap = last - first-1;
        // int target = 5;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] < target) {
        // if (first == target) {
        // first = i;
        // }
        // last = i;
        // }

        // }
        // System.out.println(gap);

        {
            /* second occurrence of target */}

        // int[] arr = {4, 7, 2, 7, 9, 7, 1};
        // int count = 0;
        // int target = 7;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == target) {
        // count ++;

        // if (count== 3) {
        // System.out.println(i);
        // break;
        // }

        // }

        // }

        // System.out.println();

        {
            /* Nth Occurrence */}

        // int arr[]={4, 7, 2, 7, 9, 7, 1};
        // int target =7;
        // int n =3;
        // int count = 0;
        // for(int i =0; i<arr.length; i++){
        // if(arr[i]==target){
        // count++;
        // if(count==n){
        // System.out.println(i);
        // break;
        // }

        // }
        // }

        // int arr[] = { 4, 7, 2, 9, 5, 8, 1 };
        // int target = 5;

        // for (int i = 0; i < arr.length; i++) {
        // if(arr[i]>target){
        // System.out.println(arr[i]);
        // }
        // }

        {
            /* Count Even & Odd Numbers */}

        // int arr[] = { 2, 5, 8, 3, 10, 7, 4, 9 };
        // int evenCount = 0;
        // int oddCount = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 == 0) {
        // evenCount++;
        // System.out.println("Even is." + " " + arr[i]);
        // } else {
        // oddCount++;
        // System.out.println("Odd is." + " " + arr[i]);
        // }
        // }
        // System.out.println("Total evenCount "+evenCount);
        // System.out.println("Total oddCount "+oddCount);

        {
            /* Sum of Even Numbers */}

        // int arr[] = { 2, 5, 8, 3, 10, 7, 4, 9 };
        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 == 0) {
        // sum = sum + arr[i];
        // }
        // }
        // System.out.println(sum);

        {
            /* Sum of odd Numbers */}

        // int arr[] = { 2, 5, 8, 3, 10, 7, 4, 9 };
        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 ==1) {
        // sum = sum + arr[i];
        // }
        // }
        // System.out.println(sum);

        {
            /* Max evenNumber */}
        // int arr[] = { 2, 5, 18, 3, 10, 7, 4, 9 };
        // int Max = -1;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 == 0) {

        // if (arr[i] > Max) {
        // Max = arr[i];
        // }

        // }

        // }

        // System.out.println(Max);

        {
            /* Maximum Odd Number */}
        // int arr[] = { 2, 5, 18, 3, 10, 7, 4, 9 };
        // int maxOdd = -1;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 == 1) {
        // if (arr[i] > maxOdd) {
        // maxOdd = arr[i];
        // }
        // }
        // }
        // System.out.println(maxOdd);

        {
            /* Minimum Even Number */}

        // int arr1[] = { 12, 5, 18, 3, 10, 7, 4, 9 };
        // int minEven = Integer.MAX_VALUE;
        // for (int i = 0; i < arr1.length; i++) {
        // if (arr[i] % 2 == 0) {
        // if (arr1[i] < minEven) {
        // minEven = arr1[i];
        // }
        // }
        // }
        // System.out.println(minEven);

        /* Round 1: Even Sum, Count & Average */

        // int arr[] = { 4, 7, 12, 9, 16, 3,2,3,4,5,5,6,6, 20, 5 };
        // int count = 0;
        // int sum = 0;
        // int target = 0;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 == target) {
        // sum = sum + arr[i];
        // count++;

        // }
        // }
        // double average = (double) sum / count;
        // System.out.println("Sum = " + sum);
        // System.out.println("Average = " + average);
        // System.out.println("Count = " + count);

        // int a = 17;
        // int b = 4;

        // System.out.println(a / b);
        // System.out.println((double) a / b);
        // System.out.println((int) 9.8);

        /* positive negative */
        // int arr[] = { 4, -7, 0, 12, -9, 16, 0, -3, 20, 5 };
        // int positive = 0;
        // int negative = 0;
        // int zero = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > 0) {

        // positive++;

        // } else if (arr[i] < 0) {
        // negative++;
        // } else if (arr[i] == 0) {
        // zero++;
        // }
        // }
        // System.out.println(positive);
        // System.out.println(negative);
        // System.out.println(zero);

        /* positiveSum negativeSum */
        // int arr[] = { 4, -7, 0, 12, -9, 16, 0, -3, 20, 5 };
        // int positiveSum = 0;
        // int negativeSum = 0;
        // int zeroSum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > 0) {
        // // positiveSum = positiveSum + arr[i];
        // positiveSum+=arr[i];
        // } else if (arr[i] < 0) {
        // // negativeSum = negativeSum + arr[i];
        // negativeSum+=arr[i];

        // } else if (arr[i] == 0) {
        // // zeroSum = zeroSum + arr[i];
        // zeroSum+=arr[i];
        // }
        // }
        // System.out.println("positiveSum "+positiveSum);
        // System.out.println("negativeSum "+negativeSum);
        // System.out.println("zeroSum "+zeroSum);

        /* evenCount evenSum oddCount oddSum */
        // int arr[] = { 4, -7, 0, 12, -9, 16, 0, -3, 20, 5 };
        // int evenSum = 0;
        // int evenCount = 0;
        // int oddSum = 0;
        // int oddCount = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] % 2 == 0) {
        // evenSum = evenSum + arr[i];
        // evenCount++;
        // } else {
        // oddSum += arr[i];
        // oddCount++;
        // }
        // }
        // System.out.println(evenSum);
        // System.out.println(evenCount);
        // System.out.println(oddSum);
        // System.out.println(oddCount);

        /* Largest number, Smallest number, Total sum */

        // int arr[] = { 4, -7, 0, 12, -9, 16, 0, -3, 20, 5 };
        // int max = Integer.MIN_VALUE;
        // int min = Integer.MAX_VALUE;
        // int sum = 0;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > max) {
        // max = arr[i];

        // } else if (arr[i] < min) {

        // min = arr[i];

        // }
        // sum += arr[i];
        // }
        // System.out.println(max);
        // System.out.println(min);
        // System.out.println(sum);

        /* Largest number, Smallest number */

        // int arr[] = { 4, -7, 0, 12, -9, 16, 0, -3, 20, 5 };
        // int max = Integer.MIN_VALUE;
        // int min = Integer.MAX_VALUE;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > max) {
        // max = arr[i];

        // } else if (arr[i] < min) {

        // min = arr[i];

        // }
        // }
        // System.out.println(max);
        // System.out.println(min);

        // int arr[] = {-10, -5, -2, -18};

        // int max = Integer.MIN_VALUE;
        // int min = Integer.MAX_VALUE;
        // boolean foundPositive = false;

        // for (int i = 0; i < arr.length; i++) {

        // if (arr[i] > max) {
        // max = arr[i];
        // }

        // if (arr[i] < min) {
        // min = arr[i];
        // }

        // if (arr[i] > 0) {
        // foundPositive = true;
        // }
        // }

        // System.out.println("Maximum = " + max);
        // System.out.println("Minimum = " + min);
        // System.out.println("Found Positive = " + foundPositive);

        /* Maximum Positive, Minimum Negative, Positive Count, Negative Count */
        // int arr[] = { 5, -8, 12, 0, -3, 7, 0, -15 };
        // int maxPositive = Integer.MIN_VALUE;
        // int minNegative = Integer.MAX_VALUE;
        // int positiveCount = 0;
        // int negativeCount = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > maxPositive) {

        // maxPositive = arr[i];
        // }
        // if (arr[i] < minNegative) {
        // minNegative = arr[i];
        // }
        // if (arr[i] > positiveCount) {
        // positiveCount++;
        // }
        // if (arr[i] < negativeCount) {
        // negativeCount++;
        // }

        // }
        // System.out.println(maxPositive);
        // System.out.println(minNegative);
        // System.out.println(positiveCount);
        // System.out.println(negativeCount);

        /* Separate Sum + Count + Average */

        // int arr[] = { 10, -5, 20, -8, 0, 15, -2, 6 };
        // int PositiveSum = 0;
        // int NegativeSum = 0;
        // int PositiveCount = 0;
        // int NegativeCount = 0;

        // double PositiveAverage = 0.0;
        // double NegativeAverage = 0.0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > 0) {
        // PositiveSum += arr[i];
        // PositiveCount++;
        // }

        // if (arr[i] < 0) {
        // NegativeSum += arr[i];
        // NegativeCount++;
        // }

        // }
        // if (PositiveCount > 0) {
        // PositiveAverage = (double) PositiveSum / PositiveCount;
        // }

        // if (NegativeCount > 0) {
        // NegativeAverage = (double) NegativeSum / NegativeCount;
        // }
        // System.out.println(PositiveSum);
        // System.out.println(NegativeSum);
        // System.out.println(PositiveCount);
        // System.out.println(NegativeCount);
        // System.out.println(PositiveAverage);
        // System.out.println(NegativeAverage);

        /* Second Largest Positive */
        // int arr[] = { 12, -5, 8, 25, 0, 18, -2, 30, 18 };
        // int arr[] = {10, 10, 8, 5};
        // int largest = 0;
        // int secondLargest = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > 0 && arr[i] > largest) {
        // secondLargest = largest;
        // largest = arr[i];
        // } else if (arr[i] > 0 && arr[i] < largest && arr[i] > secondLargest)
        // secondLargest = arr[i];
        // }
        // System.out.println(largest);
        // System.out.println(secondLargest);

        /* Largest Positive, Second Largest Positive ,Third Largest Positive */
        // int arr[] = { -12, 45, 20, -5, 45, 30, 0, 15 };
        // int largestPositive = 0;
        // int secondPositive = 0;
        // int thirdPisitive = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > 0 && arr[i] > largestPositive) {
        // thirdPisitive = secondPositive;
        // secondPositive = largestPositive;
        // largestPositive = arr[i];
        // } else if (arr[i] > 0 && arr[i] < largestPositive && arr[i] > secondPositive)
        // {
        // thirdPisitive = secondPositive;
        // secondPositive = arr[i];
        // } else if (arr[i] > 0 && arr[i] < secondPositive && arr[i] > thirdPisitive) {
        // thirdPisitive = arr[i];
        // }
        // }
        // System.out.println(largestPositive);
        // System.out.println(secondPositive);
        // System.out.println(thirdPisitive);

        // int arr[] = { 10, 20, 30, 40, 50 };

        // int temp = arr[arr.length - 1];

        // for (int i = arr.length - 1; i > 0; i--) {
        // arr[i] = arr[i - 1];
        // }

        // arr[0] = temp;
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        // int arr[] = { 10, 20, 30, 40 };
        // int temp = arr[arr.length - 1];

        // for (int i = arr.length - 1; i > 0; i--) {
        // arr[i] = arr[i - 1];
        // }
        // arr[0] = temp;
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        /* Remove Duplicate Elements */

        // int arr[] = { 10, 20, 10, 30, 20, 40, 30 };

        // for (int i = 0; i < arr.length; i++) {
        // boolean duplicate = false;
        // for (int j = 0; j < i; j++) {
        // if (arr[i] == arr[j]) {
        // duplicate = true;
        // break;
        // }
        // }
        // if (!duplicate) {
        // System.out.println(arr[i] + " ");
        // }
        // }

        /* Remove Duplicate Elements */

        // int arr[] = { 5, 8, 5, 2, 8, 9 };
        // for (int i = 0; i < arr.length; i++) {
        // boolean duplicate = false;
        // for (int j = 0; j < i; j++) {
        // if (arr[i] == arr[j]) {
        // duplicate = true;
        // break;
        // }
        // }
        // if (!duplicate) {
        // System.out.println(arr[i] + " ");
        // }
        // }

        /* Missing Number */

        // int arr[] = {1, 2, 3, 5, 6};
        // int sum =0;
        // for(int i=0; i<arr.length;i++){
        // sum=sum +arr[i];

        // }
        // int n=6;
        // int expectedSum =n*(n+1)/2;
        // int Missing =expectedSum-sum;
        // System.out.println("Missing Number: "+Missing);

        // int arr[] = { 1, 2, 4, 5 };
        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // sum += arr[i];
        // }
        // int n = 5;
        // int expectedSum = n * (n + 1) / 2;
        // int Missing = expectedSum - sum;
        // System.out.println("Missing Number: " + Missing);

        // int arr[] = { 1, 2, 3, 4, 6, 7 };
        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // sum += arr[i];
        // }
        // int n = 7;
        // int expectedSum = n * (n + 1) / 2;
        // int Missing = expectedSum - sum;
        // System.out.println("Missing Number: " + Missing);

        /* Count Duplicate Elements */
        // int arr[] = { 10, 20, 10, 30, 20, 40, 10 };

        // boolean visited[] = new boolean[arr.length];
        // for (int i = 0; i < arr.length; i++) {
        // if (visited[i]) {
        // continue;
        // }
        // int count = 1;
        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[i] == arr[j]) {
        // count++;
        // visited[j] = true;
        // }
        // }
        // if (count > 1) {
        // System.out.println(arr[i] + " = " + count + " times");
        // }
        // }

        /* Second Smallest Element */
        // int arr[] = { 45, 20, 10, 35, 5, 20 };
        // int smallest = Integer.MAX_VALUE;
        // int secondSmallest = Integer.MAX_VALUE;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] < smallest) {
        // secondSmallest=smallest;
        // smallest = arr[i];
        // }
        // }
        // System.out.println(smallest);
        // System.out.println(secondSmallest);

        // int arr[] = { 45, 20, 10, 35, 5, 20 };

        // int smallest = Integer.MAX_VALUE;
        // int secondSmallest = Integer.MAX_VALUE;

        // for (int i = 0; i < arr.length; i++) {

        // if (arr[i] < smallest) {
        // secondSmallest = smallest;
        // smallest = arr[i];
        // } else if (arr[i] > smallest && arr[i] < secondSmallest) {
        // secondSmallest = arr[i];
        // }
        // }

        // System.out.println("Smallest = " + smallest);
        // System.out.println("Second Smallest = " + secondSmallest);

        /* Left Rotation By One */
        // int arr[] = { 10, 20, 30, 40, 50 };
        // int temp = arr[0];
        // for (int i = 0; i < arr.length - 1; i++) {
        // arr[i] = arr[i + 1];
        // }
        // arr[arr.length - 1] = temp;
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        /* Third Smallest Distinct Element */

        // int arr[] = { 15, 8, 3, 12, 5, 3, 10, 8 };
        // int smallest = Integer.MAX_VALUE;
        // int secondSmallest = Integer.MAX_VALUE;
        // int thirdSmallest = Integer.MAX_VALUE;
        // int fourthSmallest = Integer.MAX_VALUE;

        // for (int index = 0; index < arr.length; index++) {

        // if (arr[index] < smallest) {
        // thirdSmallest = secondSmallest;
        // secondSmallest = smallest;
        // smallest = arr[index];

        // } else if (arr[index] > secondSmallest &&
        // arr[index] < thirdSmallest) {
        // fourthSmallest = thirdSmallest;
        // thirdSmallest = arr[index];
        // }
        // }
        // System.out.println("smallest " + smallest);
        // System.out.println("secondSmallest " + secondSmallest);
        // System.out.println("thirdSmallest " + thirdSmallest);
        // System.out.println("fourthSmallest " + fourthSmallest);

        // int array[] = { 12, 3, 4, 6, 1, 45, 56, 665, 456, 64, };
        // int Smallest = Integer.MAX_VALUE;
        // int secondSmallest = Integer.MAX_VALUE;
        // int thirdSmallest = Integer.MAX_VALUE;
        // int fourthSmallest = Integer.MAX_VALUE;
        // int fivthSmallest = Integer.MAX_VALUE;

        // for (int index = 0; index < array.length; index++) {
        // if (array[index] < Smallest) {
        // fivthSmallest = fourthSmallest;
        // fourthSmallest = thirdSmallest;
        // thirdSmallest = secondSmallest;
        // secondSmallest = Smallest;
        // Smallest = array[index];
        // }

        // else if (array[index] > Smallest && array[index] < secondSmallest) {
        // fivthSmallest = fourthSmallest;
        // fourthSmallest = thirdSmallest;
        // thirdSmallest = secondSmallest;
        // secondSmallest = array[index];
        // }

        // else if (array[index] > secondSmallest && array[index] < thirdSmallest) {
        // fivthSmallest=fourthSmallest;
        // fourthSmallest = thirdSmallest;
        // thirdSmallest = array[index];
        // }

        // else if (array[index] > thirdSmallest && array[index] < fourthSmallest) {
        // fivthSmallest = fourthSmallest;
        // fourthSmallest = array[index];

        // } else if (array[index] > fourthSmallest && array[index] < fivthSmallest) {
        // fivthSmallest=array[index];
        // }
        // }
        // System.out.println("Smallest " + Smallest);
        // System.out.println("secondSmallest " + secondSmallest);
        // System.out.println("thirdSmallest " + thirdSmallest);
        // System.out.println("fourthSmallest " + fourthSmallest);
        // System.out.println("fivthSmallest "+fivthSmallest);

        /* Move All Negative Numbers */

        int arr[] = { 1, -2, 3, -4, 5, -6 };
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                int temp = arr[index];
                arr[index] = arr[i];
                arr[i] = temp;

                index++;

            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}