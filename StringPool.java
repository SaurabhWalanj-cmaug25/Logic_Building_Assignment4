
class StringPool{
	public static void main(String[] args){
		String str1 = new String("Saurabh");
		String str2 = str1.intern();
		String str3 = "Saurabh";
	
		if(str2==str3){
			System.out.println("str3 is pointing to str1 in String Pool");
		}
		else
		{
			System.out.println("str3 is not pointing to str1");
		}
		
	
	} 
} 