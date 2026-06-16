package strings_programs;

public class StringAndObjectAndMain {

	public void maibu(String s) {
		System.out.println("String called");
	}

	public void maibu(Object obj) {
		System.out.println("object called");
	}

	public static void main(String[] args) {
		StringAndObjectAndMain s = new StringAndObjectAndMain();
		s.maibu(null);
	

	}
}
