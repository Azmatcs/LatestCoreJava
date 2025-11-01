package PatternPrograms;

public class Number4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int k=1;
		int row=6;
		for(int i=1;i<=row;i++) {
			for(int j=i;j<=row;j++) {
				System.out.print(k);
				System.out.print("\t");
				k++;
			}
			System.out.println(" ");
		}

	}

}
