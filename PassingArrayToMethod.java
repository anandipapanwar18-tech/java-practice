


public class PassingArrayToMethod {


    static void demo(int[] arr){
         for(int i : arr){
            System.out.println("Array elements are " +arr[i]);
         }
    }
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6};
        
        demo(a); 
        
    }
}
