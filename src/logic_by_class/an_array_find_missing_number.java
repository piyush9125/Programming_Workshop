package logic_by_class;

public class an_array_find_missing_number {
	
	// write a program to read An array of size n-1 contains distinct integers from 1 to n. Find the missing number.
	
	public static int ismissingnumber(int arr[] ,int num) {
		int n=num*(num+1)/2;
		
		int arraysum=0;
		for(int aa:arr) {
			arraysum+=aa;
		}
		
		return n-arraysum;
	}
	
	public static void main(String args[]) {
		int arr[]= {1,2,4,5};
		int n=arr.length+1;
		
		int missingnumber=ismissingnumber(arr,n);
		
		System.out.println(" missing number is :- "+missingnumber);
	}
	
//	
//	public static void main(String args[]){
//		int a[]={1,2,4,6,8,14,7};
//
//		int max=0;
//
//
//		for(int i=0;i<a.length;i++){
//			if(max<a[i]){
//				max=a[i];
//			}
//		}
//
//		for(int i=1;i<max;i++){
//			boolean found= false;
//
//			for(int j=0;j<a.length;j++){
//				if(a[j]==i){
//					found=true;
//					break;
//				}
//			}
//
//			if(!found){
//				System.out.print(i+" ");
//			}
//		}
//
//
//

//
//	}


}
