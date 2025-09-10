import java.util.Scanner;

class CheckPalindrom {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String name = sc.nextLine().toLowerCase(); 
        int start = 0;
        int end = name.length() - 1; 
        boolean isPalindrome = true; 

        while (start < end) {
            if (name.charAt(start) != name.charAt(end)) {
                isPalindrome = false;
                break; 
            }
            start++;
            end--;
        }
		
        if (isPalindrome) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
        sc.close();
    }
}
