public class RotateArrayUsingReverse {

    static void rev(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int d = 2;

        rev(arr, 0, d - 1);          //  (2 1 3 4 5 6)
        rev(arr, d, arr.length - 1); //      (2 1 6 5 4 3)
        rev(arr, 0, arr.length - 1); //   (3 4 5 6  1 2)

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
