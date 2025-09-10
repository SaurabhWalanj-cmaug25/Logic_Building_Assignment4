import java.util.Scanner;
import java.util.Arrays;

class CountPosiAndNegative{
	public static void main(String[] args){
		int[] arr = new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 6 integers");
		
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}
		int posNum = 0;
		int negNum = 0;
		for(int nums:arr){
			if(nums >0){
			posNum++;
			}
			else{
				negNum++;
			}
		}
		
		System.out.println("Positive Nums are: " + posNum);
		System.out.println("Negative Nums are: " + negNum);
	}
}