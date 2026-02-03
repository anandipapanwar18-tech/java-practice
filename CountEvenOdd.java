public class CountEvenOdd {
    public static void main(String[] args) {
        int even=0;
        int odd=0;
        int[] arr={1,2,3,4,5,6,7,8,9};
        System.out.println("Original array elements are");
        for(int i=0; i<arr.length;i++){
        System.out.print(" "+arr[i]);       
        }
         System.out.println();
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]%2==0){
            even++;
            }else{
            odd++;
            }
        }
        System.out.println("Number of even numbers in array is "+even);
        System.out.println("Number of odd numbers in array is "+odd);
    }
}
