import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        int[] unique = new int[arr.length];
        int count = 0;

        System.out.println("enter the array elements");
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        } 
         for (int i = 0; i < arr.length; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (arr[i] == unique[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique[count] = arr[i];
                count++;
            }
        }

        System.out.println("Unique elements:");

        for (int i = 0; i < count; i++) {
            System.out.print(unique[i] + " ");
        }
    }
}
