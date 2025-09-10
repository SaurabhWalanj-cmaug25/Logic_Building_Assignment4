import java.util.Arrays;
import java.util.Scanner;


class PrintSorted{
	public static void main(String[] args){
		
		int[] arr = new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements:");
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}
		Arrays.sort(arr);
		System.out.println("Sorted Array Elemets: ");
		for(int nums:arr){
		System.out.print(nums + " ");
		}
	}	
}