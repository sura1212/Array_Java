import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Task14 {
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        } 
         int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
       System.out.println(Arrays.toString(arr));
    
     }
    }
