package Pattern;

//9
//9 7
//9 7 5
//9 7 5 3
//9 7 5 3 1

public class Pattern18 {

	public static void main(String[] args) {
		for(int i=9;i>=1;i--) {
			for(int j=9;j>=i;j--) {
				System.out.print(j+" ");
				j--;
			}
			System.out.println();
			i--;
		}
	}

}
