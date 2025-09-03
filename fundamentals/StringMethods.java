package fundamentals;
public class StringMethods {

	public static void main(String[] args) {
		String name = "test ";
		boolean result = name.equals("testing");
		System.out.println(name.length());
		System.out.println(result);
		System.out.println(name.charAt(2));
		System.out.println(name.indexOf("e"));
		System.out.println(name.isBlank());
		System.out.println(name.isEmpty());
		System.out.println(name.trim());
		System.out.println(name.replace("e", "t"));
				
	}

}
