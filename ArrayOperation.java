import java.util.*;
class ArrayOperation{
    public static void main(String[] args) {
        int[] arr=new int[100];
         Scanner sc =new Scanner(System.in);
        System.out.println("enter the no of elements");
        int n =sc.nextInt();
        System.out.println("Enter the elements");
        for (int i = 0; i < n; i++) {
            arr[i] =  sc.nextInt();
        }

        // for (int i = 0; i < n; i++) {
        //     System.out.println(arr[i]);
        // }
int ch;

        do { 

            System.out.println("Enter the choice \n1)Insert\n2)Delete\n3)Display\n4)Search\n5)exit");
             ch=sc.nextInt();
             switch (ch) {
                case 1: 
                System.out.println("Enter the position ");
                int p=sc.nextInt();
                  System.out.println("Enter the value ");
                int value=sc.nextInt();
                 for(int i=n;i>p;i--){
                   arr[i]= arr[i-1];
                 }
                 arr[p]=value;
                 n++;
                 break;

                 case 2: 
                System.out.println("Enter the position ");
                 p=sc.nextInt();
                 
                 for(int i=p;i< n-1;i++){
                    arr[i]=arr[i+1];
                 }
                 n--;
                 break;

                 case 3: 
                for (int i = 0; i < n; i++) {
                    System.out.println(arr[i]);
                     }
                 break;
                 case 4: 
                 System.out.println("Enter the elements to search");
                 int key=sc.nextInt();
                 int found=0;
                 for (int i = 0; i < n; i++) {
                    if(arr[i]==key){
                        System.out.println("Element found at index  "+ i);
                        found++;
                        break;
                    }}
                    if(found==0){
                        System.out.println("Element not found");
                    }
                break;
                  
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");

        }
        }while(ch!=5);


    }
}