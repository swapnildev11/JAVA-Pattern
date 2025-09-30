package Pattern;

//9 9 9 9 9
//7 7 7 7 7
//5 5 5 5 5
//3 3 3 3 3
//1 1 1 1 1

public class Pattern16 {

	public static void main(String[] args) {
		for(int i=9;i>=1;i--) {
			for(int j=1;j<=5;j++) {
				System.out.print(i+" ");
			}
			i--;
			System.out.println();
		}
	}

}
