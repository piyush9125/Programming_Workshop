package logic_by_class;

import java.util.HashSet;
// write a program to read Given an array and a target sum, check if any two numbers add up to the target.
public class twosumchecker {
	public static boolean pairwithsum(int arr[],int target) {
		HashSet<Integer> seen= new HashSet<>();
		
		for(int aa:arr) {
			int complement=target-aa;
			if(seen.contains(complement)) {
				return true;
			}
			seen.add(aa);
		}
		System.out.println("stored array from user : " +seen.toString());
		return false;	
		}
	
	public static void main(String args[]) {
		int a[]= {3,7,11,15};
		int target=9;
		
		if(pairwithsum(a, target)) {
			System.out.println(" we got pair of sum from array : "+target);
		}else {
			System.out.println("we did not found pair of  sum from array : "+target);
		}
	}
	

}
