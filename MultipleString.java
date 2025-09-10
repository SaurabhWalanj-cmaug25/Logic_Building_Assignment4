
class MultipleString{
	public static void main(String[] args){
		String str1 = "Saurabh";
		String str2 = "Saurabh";
		String str3 = "Saurabh";
	
		if(str1==str2 && str2==str3){
			System.out.println("Both variables point to the same object");
		}
		else
		{
			System.out.println("Both variables do not point to the same object: ");
		}
		
	
	} 
} 