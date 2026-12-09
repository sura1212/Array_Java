import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        
    
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        int evencont=0;
        int oddcont=0;
        for(int i=0; i<size;i++){
            if(arr[i]%2==0){
                evencont=evencont+1;

            }
            else{
                oddcont=oddcont+1;
            }
        }
        System.out.println("evencont="+evencont);
        System.out.println("oddcont="+oddcont);
    }
    
}
