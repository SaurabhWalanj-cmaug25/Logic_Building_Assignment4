import java.util.Scanner;
import java.util.Arrays;
import java.util.List;


class SpecificElemts{
	public static void main(String[] args){
		Integer[] arr = new Integer[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements:");
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}
		List<Integer> myList = Arrays.asList(arr);
		System.out.println("Enter The Num To Find: ");
		int findIndex = sc.nextInt();
		boolean ans = false ;
		for (int nums: myList){
			if(nums==findIndex){
				ans = true;
			}
		}
		if(ans==true){
			System.out.println("found");
		}
		else {
			System.out.println("Not found");
		}
		
	}
}