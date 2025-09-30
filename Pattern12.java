package Pattern;

//1 3 5 7 9
//1 3 5 7
//1 3 5
//1 3
//1

public class Pattern12 {
	public static void main(String[] args) {
		for(int i=9; i>=1;i--) {
           for(int j=1;j<=i;j++) {
        	   System.out.print(j+" ");
        	   j++;
           }
           i--;
           System.out.println();
		}
	}
}
