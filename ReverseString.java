import java.util.Scanner;
import java.util.Arrays;


class ReverseString{
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A String: ");
		String Name = sc.nextLine();
	
		StringBuilder newString = new StringBuilder();

		newString.append(Name);
		System.out.println("Reveser String is: " + newString.reverse());
	}
}
