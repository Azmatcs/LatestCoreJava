package NumberProgram;

public class SumoFPrimeNumbers {

	public static void main(String[] args) {
		int s=11;
		int l=29;
		int sm=0;
		for(int i=s;i<=l;i++) {
			if(p(i)) {
				System.out.println(i+" ");
				sm=sm+(i);
			}
			
			
			
		}
		
		System.out.println("sum is "+ sm);
	}
	
	public static boolean p(int n) {
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}

}
