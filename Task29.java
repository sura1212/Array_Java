import java.util.Scanner;

public class Task29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.println("Enter number of columns:");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];
        int sum=0;

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int max=0;
        for(int i=0;i<rows; i++){
            for(int j=0;j<cols; j++){
                sum=sum+arr[i][j];
            }
            if(sum<max){
                System.out.println("max sum="+max);
            }
            
        }
    }
    
}
