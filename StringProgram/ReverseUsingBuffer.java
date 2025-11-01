package StringProgram;

public class ReverseUsingBuffer {

	public static void main(String[] args) {
		String s="Aazmathhh12";
		String ss=s.toLowerCase();
		char c[]=ss.toCharArray();
		int v=0;
		int cc=0;
		for(int i=0;i<ss.length();i++) {
			if(c[i]=='a' || c[i]=='e' || c[i]=='i' || c[i]=='o' || c[i]=='u') {
				v++;
			}
			else if(c[i]>='a' && c[i]<='z') {
				cc++;
			}
		}
		System.out.println(v);
		System.out.println(cc);
		
	}

}
