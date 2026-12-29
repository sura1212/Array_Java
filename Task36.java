import java.util.Scanner;

public class Task36 {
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

        if (k <= 0 || k > s) {
            System.out.println("Invalid window size");
            return;
        }

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }

        int minSum = sum;

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i - k] + arr[i];
            minSum = Math.min(minSum, sum);
        }

        System.out.println("Maximum Sum: " + minSum);
    }
}