

class StringWithNewKey{
	public static void main(String[] args){
		String str1 = new String("Saurabh");
		String str2 = new String("Saurabh");
		
		if(str1==str2){
			System.out.println("Both variables point to the same object");
		}
		else
		{
			System.out.println("Both variables do not point to the same object: ");
		}
		
		if(str1.equals(str2))
		{
			System.out.println("Both variables have same content: ");
		}
		else 
		{
			System.out.println("Both variables do not have same content: ");
		}
	} 
} 
