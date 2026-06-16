package strings_programs;

public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Madam";
		String reverse = "";
		for(int i = str.length()-1; i >= 0; i--) {
			reverse =reverse + str.charAt(i);
		}
		if(str.equalsIgnoreCase(reverse)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println(" it is not palindrome");

			
		}
		

	}

}
