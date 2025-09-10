import java.util.Scanner;
class Print1toNSum{
	
	static int PrintSum(int n){
		int sum=0;
		for(int i = 0;i<=n;i++){
			sum = sum + i; 
		}
		return sum;
	}
	
	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Num :" );
		int num = sc.nextInt();
		int res = PrintSum(num);
		System.out.println("Sum is :" + res);
		sc.close();
		
	}
}