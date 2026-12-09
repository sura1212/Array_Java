
import java.util.Arrays;
import java.util.Scanner;

public class Task22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter K:");
        int k = sc.nextInt();

        if (size > 0) {
            k = k % size;

            int[] temp = new int[size];

            for (int i = 0; i < size; i++) {
                temp[(i + k) % size] = arr[i];
            }

            arr = temp;
        }

        System.out.println("Rotated Array:");
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
