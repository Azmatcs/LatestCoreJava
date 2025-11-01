package StringProgram;

public class SumofNumbersInString {

	public static void main(String[] args) {
		String s = "123Azmat6";
		char c[] = s.toCharArray();
		int sum = 0;
		for (int i = 0; i < s.length(); i++) {
			if (Character.isDigit(c[i])) {
				sum = sum + c[i] - '0';
			}
		}
		System.out.println(sum);

	}

}
