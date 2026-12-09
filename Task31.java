import java.util.Arrays;
import java.util.Scanner;

public class Task31 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size od array");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element");
        for(int i=0; i<size-1; i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println(" second-highest"+arr[arr.length-1]);
        System.out.println("hight elem="+arr[arr.length]);
    }
    
}
