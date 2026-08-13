package compitative;
import java.util.Scanner;
public class Searchinsertposition {
	public static int search(int[] num,int target) {
		int low=0;
		int high=num.length-1;
		while(low<=high) {
			int mid=low+(high-low)/2;
			if(num[mid]==target) {
				return mid;
			}
			else if(num[mid]>target) {
				high=mid-1;
			}
			else {
				low=mid+1;
			}
		}
		return low;
	}
public static void main(String[]args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("insert size");
	int q=sc.nextInt();
	int[] arr= new int[q];
	System.out.println("enter the elements");
	for(int i=0;i<=arr.length-1;i++) {
		arr[i]=sc.nextInt();
	}
	System.out.println("enter target");
	int target=sc.nextInt();
	int f=search(arr,target);
	System.out.println("result:"+" "+f);
}

}
