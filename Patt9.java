class Patt9{
	public static void main(String[] ats){
	
		//Upper Left
		// Danger Ahee re.....
		
		for(int i = 0; i<6; i++){
			for(int j = 5;j>i;j--){
				System.out.print(" ");
			}
			for(int k = 0;k<=i;k++){
				System.out.print("*");
			}
			
			// Upper Right
			for(int s=1;s<i+1;s++){
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		//Lower Left 
		for(int i= 0;i<5;i++){
			for(int j = 0;j<=i;j++){
				System.out.print(" ");
			}
			for(int k = 4;k>i;k--){
				System.out.print("*");
			}
			for(int s = 5; s>i;s--){
				System.out.print("*");
			}
			System.out.println();
		}
		//Lower Right
	}
}