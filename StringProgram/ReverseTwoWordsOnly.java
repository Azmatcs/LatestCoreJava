package StringProgram;

public class ReverseTwoWordsOnly {

	public static void main(String[] args) {
		 String s="Azmat Ali Bihar";
	       
	        String t="Ali Bihar";
	        String sp[]=t.split(" ");
	        String rev="";
	        for(int i=0;i<sp.length;i++){
	            String w=sp[i];
	            String r="";
	            for(int j=w.length()-1;j>=0;j--){
	                r=r+w.charAt(j);
	            }
	            rev=rev+r+" ";
	        }
	        String res=s.replace(t,rev);
	        System.out.println(res);

	}

}
