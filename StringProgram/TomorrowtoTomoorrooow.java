package StringProgram;

public class TomorrowtoTomoorrooow {

	public static void main(String[] args) {
		String s="tomorrow";
		StringBuffer sb=new StringBuffer();
		char c[]=s.toCharArray();
		int cn=0;
		for(Character ch:c) {
			if(ch=='o') {
				cn++;
				sb.append("$".repeat(cn));
			}
			else {
				sb.append(ch);
			}
			
		}
		System.out.println(sb);

	}

}
