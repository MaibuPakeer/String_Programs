package strings_programs;

public class CheckStringContainsOnlyDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "12345";
        boolean digit = true;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch < '0' || ch > '9') {
                digit = false;
                break;
            }
        }

        System.out.println(digit);

	}

}
