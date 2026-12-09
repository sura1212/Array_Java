import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Task10 {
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
        System.out.println("Second Largest Element="+arr[arr.length-1]);
        System.out.println("Second Smallest Element="+arr[1]);
     }
    
}
