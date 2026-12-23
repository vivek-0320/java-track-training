package memorydemo;

public class StringPoolDemo {
	public static void main(String[] args) {
		String a = "Insurance";
		String b = "Insurance";
		String c = new String("Insurance");

		System.out.println(a == b);
		System.out.println(a == c);
		System.out.println(b.equals(c));
	}

}
