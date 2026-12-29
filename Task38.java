import java.util.Scanner;

public class Task38 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int n = sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the elementr");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the window in size");
        int k =sc.nextInt();

        int max = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {
                sum = sum + arr[j];

                if (sum == k) {
                    int l = j - i + 1;

                    if (l > max) {
                        max = l;
                    }
                }
            }
        }

        System.out.println(max);
    }
}