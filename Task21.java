
import java.util.Arrays;
import java.util.Scanner;

public class Task21 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        if (size > 0) {
            int tem = arr[0];

            for (int i = 0; i < size - 1; i++) {
                arr[i] = arr[i + 1];
            }

            arr[size - 1] = tem;
        }

        System.out.println(Arrays.toString(arr));

        
    }
}
