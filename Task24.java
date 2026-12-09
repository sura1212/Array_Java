import java.util.Scanner;

public class Task24 {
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
        System.out.println("enter the target");
        int target=sc.nextInt();
        for(int i=0; i<size; i++){
            for(int j=0;j<size-1;j++){
                if(arr[i]+arr[j]== target){
                    System.out.println("the target is fonde"+ arr[i] +" "+ arr[j]);
                }
            }
        }
    }
    
}
