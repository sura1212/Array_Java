import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        
    
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        } 
        int[] copy = Arrays.copyOf(arr, 3);
       System.out.println(Arrays.toString(copy));
    }
    
}
