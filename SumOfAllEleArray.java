import java.util.Scanner;
import java.util.Arrays;

class SumOfAllEleArray{
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
		
		for(int i=0 ;  i < arr.length; i++){
			System.out.println("Enter " + (i+1) + "Element");
			arr[i] = sc.nextInt();
		}
		int sum = 0;
		for(int num:arr){
			sum = sum + num;
		}
		System.out.println("Sum is :" + sum);
		
		sc.close();
	} 
	
	
	
}