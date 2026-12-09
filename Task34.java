import java.util.Scanner;

public class Task34 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size-1];
        for(int i=0; i<=size-1; i++){
            arr[i]=sc.nextInt();

        }
        int sum=0;
        for(int i=0; i<size; i++){
            sum=sum+arr[i];

        }
        long ex=(long) size*(size-1)/2;
        long sumid=ex-sum;
        System.out.println(sumid);

    }
}
