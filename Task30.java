import java.util.HashSet;
import java.util.Scanner;

public class Task30 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0; i<=size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the tagran");
        int tagran=sc.nextInt();
        HashSet<Integer> set=new  HashSet<>();
        int i;
        for( i=0;i<=size-1;i++){
            int comm=tagran-arr[i];
            if(set.contains(comm)){
                System.out.println(comm +""+arr[i]);
            }
        }
        set.add(arr[i]);

    }
    
}
