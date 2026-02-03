public class SecondLargest {
     public static void main(String[] args) {
        int[] arr={20,30,10,5,2,90};

      int max =arr[0];
      int second= Integer.MIN_VALUE;
         for (int i = 1; i < arr.length; i++) {
                      if(arr[i]>max){
                        second=max;
                        max=arr[i];

                      }
            if(arr[i]>second && arr[i]!=max){
                second=arr[i];
            }
         }
         System.err.println("Second largest is = " + second);
        }
}
