package NumberProgram;

import java.util.Random;

public class RandomNumberinaRange {

	public static void main(String[] args) {
		System.out.println(random(10,15));
	}
public static int random(int min,int max) {
	Random r=new Random();
	
	return r.nextInt(max-min+1)+min;
}
}
