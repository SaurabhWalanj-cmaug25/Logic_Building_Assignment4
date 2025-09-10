import java.util.Scanner;
import java.util.Arrays; 

class FindIndex{
	public static void main(String[] arg){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter Elemets: ");
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter Elem to Find Its Index: ");
		int key = sc.nextInt();
		int ans = Arrays.binarySearch(arr,key);
		
		
		System.out.println("Your Key Found At:" + ans + "Index");
	}
}