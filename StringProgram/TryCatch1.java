package StringProgram;

public class TryCatch1 {

	public static void main(String[] args) {
		try {
			System.out.println("try block");
			//System.exit(0);
			throw new RuntimeException("Testing");
		}
		catch(Exception e) {
			System.out.println("catch block");
		}
		finally {
			System.out.println("Finally Block");
		}System.out.println("Outside Block");
	}

}
