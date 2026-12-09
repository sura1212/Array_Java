import java.util.Arrays;
import java.util.Scanner;

public class Task23 {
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
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 == 0) {
                temp[index] = arr[i];
                index++;
            }
        }
        for(int i=0; i<size;i++){
             if (arr[i] % 2 != 0) {
                temp[index] = arr[i];
                index++;
            }

        }
        System.out.println(Arrays.toString(temp));

    }
}
