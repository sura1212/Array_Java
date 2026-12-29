import java.util.Scanner;

public class Task37 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int s = sc.nextInt();

        int[] arr = new int[s];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the window size: ");
        int k = sc.nextInt();
     }
}
