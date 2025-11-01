package NumberProgram;

public class LeapYearinaRange {

	public static void main(String[] args) {
		int s = 1900;
		int l = 2000;
		for (int i = s; i <= l; i++) {
			if (LeapYr(i)) {
				System.out.print(i + " ");
			}
		}

	}

	public static boolean LeapYr(int year) {
		if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
			return true;
		} else {
			return false;
		}
	}

}
