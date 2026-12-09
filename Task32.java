import java.util.Arrays;
import java.util.Scanner;

public class Task32 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        int index = 0;
        for (int i = 0; i < size; i++) {

            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        while (index < size) {
            arr[index] = 0;
            index++;
        }

        System.out.println(Arrays.toString(arr));
    }
    
}
