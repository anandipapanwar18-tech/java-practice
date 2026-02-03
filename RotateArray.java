    // public class RotateArray {
    //     public static void main(String[] args) {
    //         int[] arr={2,4,5,7,8,9};
    //         int[] arr2=new int[6];   //d=3      
    //         for (int i = 3; i < arr.length; i++) {
    //             arr2[i]=arr[i];
    //             System.out.println(arr2[i]);
    //         }
    //     for (int i = 0; i < 3; i++) {
    //     arr2[i] = arr[i];
    //     System.out.println(arr2[i]);
    // }            }

    //     }



        

public class RotateArray {
    public static void main(String[] args) {
        int[] arr={2,4,5,7,8,9};
        int[] arr2=new int[6];   
        int d=3;
            
            int k=0;
            for (int i = d; i < arr.length; i++) {
                arr2[k]=arr[i];
                // System.out.println(arr2[j]);
                k++;
            }
    
            int j = d;
            for (int i = 0; i < 3; i++) {
                arr2[j] = arr[i];
                // System.out.println(arr2[j]);
                j++;
            }


            for(int i = 0; i < arr.length; i++) {
                arr[i]=arr2[i];
                System.out.println(arr[i]);
             }
        }
 }
