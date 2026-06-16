package strings_programs;

public class CountVowelAndConsonant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "Programming";
	        int vowels = 0, consonants = 0;

	        str = str.toLowerCase();

	        for(char ch : str.toCharArray()) {
	            if(ch >= 'a' && ch <= 'z') {
	                if("aeiou".indexOf(ch) != -1)
	                    vowels++;
	                else
	                    consonants++;
	            }
	        }

	        System.out.println("Vowels: " + vowels);
	        System.out.println("Consonants: " + consonants);

	}

}
