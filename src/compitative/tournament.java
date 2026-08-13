package compitative;
import java.util.*;

public class tournament {
	public static int tournament(int n){
		int matches=0;
		while(n>1) {
			
			if(n%2==0) {
				matches += n/2;
				n=n/2;
			}
			else {
				matches += (n-1)/2;
				n= ((n-1)/2)+1;
			}
		}
		return matches;
	
	}
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number of teams");
		int n=sc.nextInt();
		int u=tournament(n);
		System.out.println("matches required are:"+u);
	}
}




	
