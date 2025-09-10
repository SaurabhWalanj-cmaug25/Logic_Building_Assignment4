//jagged array 
import java.util.*;
class Main {
    
   static void Print(int arr[][]){
        for(int[] x: arr){
            for(int y:x){
                System.out.print(y+" ");
            }
            System.out.println();
        }
    }
    
    
    
    
    public static void JaggedArray(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Num of Rows:");
    int row = sc.nextInt();
    int arr[][] = new int[row][];
    
    for(int i=0; i<arr.length;i++){
        System.out.println("Enter the Number of columns for "+ i + " row");
        int col = sc.nextInt();
        arr[i] = new int[col];
        for(int j=0 ; j < arr[i].length;j++){
            System.out.println("Enter Element: ");
            arr[i][j] = sc.nextInt();
        }
    }
    
    Print(arr);
    
    
    
    
    
    
    
    }
}