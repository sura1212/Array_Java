import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        
    
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        } 
        System.out.println("enter the target"); 
        int target=sc.nextInt();
        for(int i=0; i<size; i++){
            if(arr[i]==target){
                System.out.println("the element is fond="+arr[i]);
            }
        }
    }
    
}
