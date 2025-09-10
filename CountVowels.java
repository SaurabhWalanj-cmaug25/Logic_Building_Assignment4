import java.util.Scanner;
import java.util.Arrays;


class CountVowels{
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A String: ");
		String Name = sc.nextLine().toLowerCase();
		int count = 0;
		for(int j = 0;j<Name.length();j++){
			char ch = Name.charAt(j);
			if((ch == 'a' || ch=='e' || ch== 'i' || ch== 'o' || ch== 'u')){
			count++ ;
			}
		}
		System.out.println(Name.length());
		System.out.println("Vowels in String are: " + count);
	sc.close();
	}
}