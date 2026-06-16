package strings_programs;

public class MinimumWindowSubString {

	public static void main(String[] args) {

		String s = "ADOBECODEBANC";
		String t = "ABC";

		String minWindow = "";

		for (int i = 0; i < s.length(); i++) {

			for (int j = i + 1; j <= s.length(); j++) {

				String sub = s.substring(i, j);

				boolean containsAll = true;

				for (int k = 0; k < t.length(); k++) {

					if (!sub.contains("" + t.charAt(k))) {
						containsAll = false;
						break;
					}
				}

				if (containsAll) {

					if (minWindow.equals("") || sub.length() < minWindow.length()) {

						minWindow = sub;
					}
				}
			}
		}

		System.out.println("Minimum Window: " + minWindow);
	}
}
