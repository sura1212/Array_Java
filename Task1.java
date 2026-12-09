import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<size;i++){
            System.out.print(arr[i]);
        }
    }
    
}
