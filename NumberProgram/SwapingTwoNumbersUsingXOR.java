package NumberProgram;

public class SwapingTwoNumbersUsingXOR {

	public static void main(String[] args) {
	int a=55;
	int b=69;
	
	a=a^b;
	b=a^b;
	a=a^b;
	
	
	System.out.println(a);
	System.out.println(b);

	}

}
