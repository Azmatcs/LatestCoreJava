package StringProgram;

public class StringPattern {

	public static void main(String[] args) {
		String s="Azmat";
		for(int i=s.length();i>0;i--) {
			//for(int i=1;i<=s.length();i++){
			System.out.println(s.substring(0,i));
		}
	}

}
