import java.util.Arrays;
import java.util.Scanner;

public class Task25 {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        int index=0;
        int temp[] =new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int max=0;
        for(int i=0; i<size;i++){
            for(int j=1;i<size-1; j++){
                int diff =arr[j]-arr[i];
                if(diff<max){
                    max=arr[j]-arr[i];
                }
            }
        }
        System.out.println("max diff="+max);
    }
    
}
