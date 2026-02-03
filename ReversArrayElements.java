public class ReversArrayElements {
    public static void main(String[] args) {
    int[] arr={10,20,44,23,32};
    int start=0;
    int end=arr.length-1;
        while(start<end){
            int temp =arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;

        }
        System.out.println("REversed array elemenst is " );
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }


    
    
}
}
