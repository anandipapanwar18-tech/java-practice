class SumOFArrayELe{
public static void main(String[] args) {
    int[] arr={10,20,44,23,32};
    int sum=0;
    for (int i = 0; i < arr.length; i++) {
        sum +=arr[i];
    }
    System.out.println("Sum of array elements is " + sum);
}}