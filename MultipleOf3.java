import java.util.Scanner;

class MultipleOf3{
	public static void main(String[] arg){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num: ");
		int num = sc.nextInt();
		
		for(int i=1 ;i<=num; i++){
			if(i%3==0){
				System.out.print(i + " ");
			}
		}
			
	}
}