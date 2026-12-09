import java.util.Scanner;

public class Tas2 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0; i<size;i++){
           
            sum=sum+arr[i];
        }
        System.out.println("sum="+sum);
        System.out.println("average="+(sum/size));
    }
    
}
