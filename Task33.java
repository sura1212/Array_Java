import java.util.Scanner;

public class Task33 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        int currentSum = arr[0];
        int maxSum = arr[0];
        for(int i=0;i<size;i++){
           currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);

        }
        System.out.println(maxSum);
    }
    
}
