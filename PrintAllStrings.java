import java.util.Scanner;
import java.util.Arrays;

class PrintAllStrings{
	public static void main (String[] args){
		
		String[] arr = new String[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 4 Input Strings: ");
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextLine();
		}
		System.out.println("Strings are: ");
		for(String elem:arr){
			System.out.print( elem + " ");
		}
		sc.close();
		
	}
}
