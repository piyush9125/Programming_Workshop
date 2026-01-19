package logic_by_class;
import java.util.HashSet;
// write a program to find all missing number from range of arrays.
public class find_all_missing_number_from_range_of_array {
	
	public static void ismissing(int arr[]) {
		
		//find max number from array for to identify number
		
		int max=Integer.MIN_VALUE;
		for(int a1 : arr) {
			if(a1>max) {
				max=a1;
			}
		}
	//	stored array element in hashset for identiy number
		HashSet<Integer> hashnum =new HashSet<>();
		for(int aa: arr) {
			hashnum.add(aa);
		}
	//recognize to element ,is there or not for find missing number.
		System.out.print("missing number from the array:-");
		for(int i=1;i<=max;i++) {
			if(!hashnum.contains(i)) {
				System.out.print(" "+i+",");
			}
		}	
		
	}
	public static void main(String args[]) {
		int arr[]= {1,3,5,6,7,9};
		ismissing(arr);
	}

}
