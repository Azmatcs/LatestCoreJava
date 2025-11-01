package StringProgram;

public class TryCatch2 {

	public static void main(String[] args) {
		try {
			System.out.println("AA");
			throw new RuntimeException("Testing");
			
		}catch(Exception e) {
			System.out.println("BB");
		}
finally {
	System.out.println("CC");
}
	}

}
