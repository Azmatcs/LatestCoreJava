package ArrayProgram;

public class SumogMaxSubArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 2, 3, -8, 7, -1, 2, 3 };

		int r = a[0];
		for (int i = 0; i < a.length; i++) {
			int sum = 0;
			for (int j = i; j < a.length; j++) {
				sum = sum + a[j];
				r = Math.max(r, sum);
			}
		}
		System.out.println(r);
	}

}
