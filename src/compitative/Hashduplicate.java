package compitative;

import java.util.HashMap;

public class Hashduplicate {
	public static boolean search(int[] nums,int k) {
		HashMap<Integer,Integer> mp=new HashMap<>();
		for(int i=0;i<nums.length;i++) {
			if(mp.containsKey(nums[i])) {
				int prev=mp.get(nums[i]);
						
				if(i-prev<=k) {
					return true;
				}
				else {
					mp.put(nums[i],i);
				}
			}
			
					mp.put(nums[i],i);
				
			}
			
		
		return false;
		
	}
	public static void main(String[]args) {
		int[] arr= {1,2,2,1};
		int k=1;
		boolean res=search(arr,k);
		System.out.println(res);
	}

}
