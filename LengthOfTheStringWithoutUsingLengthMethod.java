package strings_programs;

public class LengthOfTheStringWithoutUsingLengthMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "Java";
	        int count = 0;

	        for(char c : str.toCharArray()) {
	            count++;
	        }

	        System.out.println(count);

	}

}
