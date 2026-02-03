// leetcode 167 

// public class TwoSum {
//     public static void main(String[] args) {
//         int[] arr={7,3,6,77,88,22 ,2 };
//         int tar=9;
//         for (int i = 0; i < arr.length; i++) {
//             for(int j= i+1;j<arr.length;j++){
//                 if(arr[i]+arr[j]==tar){
//                     System.out.println("("+i +"," +j+")");
//                 }
//             }
//         }
//     }
// }


// time complextity = o(n^2)




//leetcode 167 
import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = {7, 3, 6, 77, 88, 22, 2};
        int target = 9;

        Arrays.sort(arr);   

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            int sum = arr[i] + arr[j];

            if (sum < target) {
                i++;
            } else if (sum > target) {
                j--;
            } else {
                System.out.println("Pair found: " + arr[i] + " + " + arr[j]);
                return;
            }
        }

        System.out.println("No pair found");
    }
}
