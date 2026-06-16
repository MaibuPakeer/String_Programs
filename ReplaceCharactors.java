package strings_programs;

public class ReplaceCharactors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "Maibz";
	        String result = "";

	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            if (ch == 'z')
	                result += 'u';
	            else
	                result += ch;
	        }

	        System.out.println(result);

	}

}
