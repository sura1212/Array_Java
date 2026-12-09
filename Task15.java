import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Task15 {

     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
         int max=arr.length-1;
         for(int i=0; i<size-1; i++){
            if(max<arr[i]){
                System.out.println(" ascending order.");
                break;

            }
            else{
                System.out.println(" no ascending order.");
                break;
            }
            
         }
     }
    
}
