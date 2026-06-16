package strings_programs;

public class CountSpecialCharactors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Java@123#";
		int count = 0;

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (!((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9'))) {

				count++;
			}
		}

		System.out.println(count);

	}

}
