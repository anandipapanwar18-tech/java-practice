public class MinAndMaxElement  {
    public static void main(String[] args) {
        int[] arr={20,30,10,5,2,90};
         for (int i = 0; i < arr.length; i++) {
             System.out.println("original array elements are at the index  = " + i+ " is= " +arr[i]);
         }

         //find the maximum (largest ) element in array
         int max =arr[0];
         for (int i = 1; i < arr.length; i++) {
                      if(arr[i]>max){
                        max=arr[i];

                      }
         }
        System.out.println("Maximim element is " +max);


         //find the Minimam (largest ) element in array

         int min=arr[0];
         for (int i = 1; i < arr.length; i++) {
                      if(arr[i]<min){
                        min=arr[i];

                      }
                    }
        System.out.println("Minimam element is " +min);


    }
}
