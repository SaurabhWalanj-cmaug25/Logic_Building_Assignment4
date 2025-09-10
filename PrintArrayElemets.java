import java.util.Scanner;
import java.util.Arrays;

class PrintArrayElemets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter " + (i + 1) + " Element:");
            arr[i] = sc.nextInt();
        }
        
        System.out.println("The elements of the array are:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}