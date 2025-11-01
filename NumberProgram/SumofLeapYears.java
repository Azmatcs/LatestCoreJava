package NumberProgram;

public class SumofLeapYears {

	public static void main(String[] args) {
		int s=2000;
		int l=2016;
		int sum=0;
		for(int i=s;i<=l;i++) {
		if(l(i)) {
			System.out.print(i+" ");
			sum=sum+i;
		}	
		}
		System.out.println(sum);
	}
	public static boolean l(int n) {
		if(n%4==0 && n%100!=0 || n%400==0) {
			return true;
		}
	
	return false;

}}
