import java.util.Scanner;

public class Task7 {
     public static void main(String[] args) {
        
    
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        } 
        int posCount=0;
        int neCount=0;
        for(int i=0;  i<size; i++){
            if(arr[i]>0){
                posCount++;

            }
            else{
                neCount++;
            }
        }
        System.out.println("cont +ve="+posCount);
        System.out.println("cont -ve="+neCount);
     }
    
}
