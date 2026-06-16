package strings_programs;

public class Isomorphic {

	public static void main(String[] args) {

		String s1 = "egg";
		String s2 = "add";

		boolean isomorphic = true;

		for (int i = 0; i < s1.length(); i++) {

			for (int j = i + 1; j < s1.length(); j++) {

				if ((s1.charAt(i) == s1.charAt(j)) != (s2.charAt(i) == s2.charAt(j))) {

					isomorphic = false;
					break;
				}
			}
		}

		System.out.println(isomorphic);
	}
}
