package strings_programs;

public class CounOccuranceOfEachCharactors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "programming";

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);
			int count = 0;

			if (str.indexOf(ch) != i)
				continue;

			for (int j = 0; j < str.length(); j++) {
				if (ch == str.charAt(j))
					count++;
			}

			System.out.println(ch + " = " + count);
		}

	}

}
