package Pattern;

//9
//7 9
//5 7 9
//3 5 7 9
//1 3 5 7 9


public class Pattern17 {

	public static void main(String[] args) {
		for(int i=9;i>=1;i--) {
			for(int j=i;j<=9;j++) {
				System.out.print(j+" ");
				j++;
			}
			i--;
			System.out.println();
		}

	}

}
