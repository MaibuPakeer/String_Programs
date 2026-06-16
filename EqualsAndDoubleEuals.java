package strings_programs;

public class EqualsAndDoubleEuals {
	
	    public static void main(String[] args) {

	        String s1 = "Java";
	        String s2 = "Java";

	        System.out.println(s1 == s2);
	        System.out.println(s1.equals(s2));
	    }
	}
//=======================================================================================
//public class EqualsDemo {
//    public static void main(String[] args) {
//
//        String s1 = new String("Java");
//        String s2 = new String("Java");
//
//        System.out.println(s1 == s2);
//        System.out.println(s1.equals(s2));
//    }
//}
//=======================================================================================
//What is String Constant Pool?
//public class SCPDemo {
//    public static void main(String[] args) {
//
//        String s1 = "Java";
//        String s2 = "Java";
//
//        System.out.println(s1 == s2);
//    }
//}
//=======================================================================================
//What happens when we use new String("Java")?

//public class Test {
//    public static void main(String[] args) {
//
//        String s1 = "Java";
//        String s2 = new String("Java");
//
//        System.out.println(s1 == s2);
//        System.out.println(s1.equals(s2));
//    }
//}
//========================================================================================
//Difference Between String, StringBuffer, and StringBuilder
//Feature	    String	               StringBuffer	             StringBuilder
//Mutable	   ❌ No	               ✅ Yes	                  ✅ Yes
//Thread Safe  ✅ Yes(immutable)	   ✅ Yes (synchronized)	      ❌ No
//Performance	Slow	                Medium	                   Fast
//Memory Usage	More(createsnewobjects)  Less	                   Less
//Introduced In	Java 1.0	             Java 1.0	                  Java 1.5
//=========================================================================================
//What is intern() method?
//Ans : The intern() method is used to get the reference of a String from the String Constant Pool (SCP).
//
//Syntax
//string.intern();

//public class Intern {
//    public static void main(String[] args) {
//
//        String s1 = new String("Java");
//        String s2 = s1.intern();
//
//        System.out.println(s2 == "Java");
//    }
//}
//========================================================================================
//Strip()
//public class Trim {
//    public static void main(String[] args) {
//
//        String str = "   Java   ";
//
//        System.out.println(str.trim());
//    }
//}
//
//========================================================================================
//Strip()
//public class Strip {
//    public static void main(String[] args) {
//
//        String str = "   Java   ";
//
//        System.out.println(str.strip());
//    }
//}
//========================================================================================
//How Strings Are Stored in Memory in Java?
//
//Strings are stored in two places:
//
//String Constant Pool (SCP)
//Heap Memory
