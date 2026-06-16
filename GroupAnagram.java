package strings_programs;

import java.util.Arrays;

public class GroupAnagram {
    public static void main(String[] args) {

        String[] arr = {"eat", "tea", "ate", "bat"};

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].equals(""))
                continue;

            System.out.print(arr[i] + " ");

            for (int j = i + 1; j < arr.length; j++) {

                char[] a = arr[i].toCharArray();
                char[] b = arr[j].toCharArray();

                Arrays.sort(a);
                Arrays.sort(b);

                if (new String(a).equals(new String(b))) {
                    System.out.print(arr[j] + " ");
                    arr[j] = "";
                }
            }

            System.out.println();
        }
    }
}