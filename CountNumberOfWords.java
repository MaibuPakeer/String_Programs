package strings_programs;

public class CountNumberOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  String str = "Maibu is very good boy";
	        String[] words = str.trim().split("\s+");
	        System.out.println(words.length);

	}

}
