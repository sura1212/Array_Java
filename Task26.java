
import java.util.Scanner;

public class Task26 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int size1 = sc.nextInt();

        System.out.println("Enter the number of columns:");
        int size2 = sc.nextInt();

        int[][] arr = new int[size1][size2];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < size1; i++) {
            for (int j = 0; j < size2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter second matrix:");
        
        int[][] arr2=new int[size1][size2];
        for (int i = 0; i <size1 ; i++) {
            for (int j = 0; j < size1; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }
        int[][] sum=new int[size1][size2];
        for(int i=0; i<size1; i++){
            for(int j=0;j<size2;j++){
                sum[i][j]=arr[i][j]+arr2[i][j];
            }
        }
        for(int i=0; i<size1;i++){
            for(int j=0; j<arr[i].length;j++){
                System.out.println(sum[i][j ] + " ");
            }
        }
   

        

        
       
    }
}
