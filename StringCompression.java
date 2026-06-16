package strings_programs;

public class StringCompression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "aabcc";
	        String result = "";

	        int count = 1;

	        for (int i = 1; i <= str.length(); i++) {

	            if (i < str.length() &&
	                str.charAt(i) == str.charAt(i - 1)) {

	                count++;
	            }
	            else {

	                result += str.charAt(i - 1);
	                result += count;
	                count = 1;
	            }
	        }

	        System.out.println(result);

	}

}
