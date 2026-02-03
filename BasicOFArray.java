import java.util.*;
class BasicOFArray{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        //first way to initilize array
        int[] a={13,45,66,33,22};
        for (int i = 0; i < a.length; i++) {
            System.out.println("arrayl element at indext " +i +" is= "+ a[i]);
        }
     System.err.println("\n\n");



        //assining the new value to the array or replacing the array element with new element 
         a[3]=90;
        System.out.println("replaced array elements is "+ a[3]);

       for (int i = 0; i < a.length; i++) {
            System.out.println("updated arrayl element at indext " +i +" is= "+ a[i]);
        }

    System.err.println("\n\n");



         //second way to declare array 
        //here i am taking array elements from the user usning Scanner class from java.util package

        int[] arr = new int[5];
         for (int i = 0; i < 5; i++) {
            System.err.print("Enter the elements of array at index : "+ i+ " : ");
             arr[i ]= sc.nextInt();
         }
         for (int i = 0; i < 5 ; i++) {
             System.out.println("arrayl element at indext " +i +" is= "+ arr[i]);
         }
        
     System.err.println("\n\n");



          //third way to declare array
        int[] array = new int[]{10,20,30,40,50};
        for (int i = 0; i < a.length; i++) {
            System.out.println("arrayl element at indext " +i +" is= "+ array[i]);
        }
    
        System.err.println("\n\n");



        //finding the product of array elements (third array)
        int product=1;
         for (int i = 0; i < a.length; i++) {
                product= product* array[i];
        }

            System.out.println("product of array elements is= "+  product);

    }
}
