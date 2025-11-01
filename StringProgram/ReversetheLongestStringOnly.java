package StringProgram;

public class ReversetheLongestStringOnly {

	public static void main(String[] args) {
		//String ss= "Java is Best Prograimming";
		//String s[]=ss.split(" ");
		String s[] = {"Selenium","Java","Python"};
		int l = 0;
		String t=s[0];
		String lgString ="";
		String rev = "";
		for(int i=0;i<s.length;i++) {
		if (s[i].length() > l) {
			l = s[i].length();
			lgString = s[i];
		}}
		for (int i = lgString.length() - 1; i >= 0; i--) {
			rev = rev + lgString.charAt(i);
		}
		System.out.println(rev);
		System.out.println(lgString);
	}

}
