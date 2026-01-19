package logic_by_class;

public class merge_two_array_and_sort_them {
	
	
	public static int[] merging(int arr1[],int arr2[]){
		int m=arr1.length;
		int n=arr2.length;
		
		int mergearray[]= new int[m+n];
		
		int i=0;
		int j=0;
		int k=0;
		
		while(i<m && j<n) {
			if(i<m) {
				mergearray[k++]=arr1[i++];
			}else {
				mergearray[k++]=arr2[j++];
			}
		}
		
		while(i<m) {
			mergearray[k++]=arr1[i++];
		}
		while(j<n) {
			mergearray[k++]=arr2[j++];
		}
		
		return  mergearray;
	}
	
	public static int [] sorted(int arr[]) {
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int tem=arr[j];
					arr[j]=arr[i];
					arr[i]=tem;
				}
			}
		}
		
		
		return arr;
		
	}
	
	public static void main(String args[]) {
		int a[]= {23,43,2,87,5};
		int b[]= {94,24,77,54,9};
		int merge[]= merging(a,b);
		
		int sorting[]=sorted(merge);
		
		
		System.out.println("we merged two array and print with sorting");
		for(int arr : sorting) {
			System.out.print(arr+" ");
		}
		}
	
	

}









// second logic of code 


//public static void main(String args[]){
// int a[]={12,34,34,95,23,32,65,98};
// int b[]={2,6,3,45,97,33,55};
// int merged[]=new int[a.length+b.length];
//
//
// for(int i=0;i<a.length;i++){
//	merged[i]=a[i];
// }
// System.out.println(Arrays.toString(merged));
//
//
// for(int j=0;j<b.length;j++){
//	merged[a.length+j]=b[j];
// }
//
// System.out.println(Arrays.toString(merged));
//
//
// for(int i=0;i<merged.length;i++){
//	for(int j=i+1;j<merged.length;j++){
//		if(merged[i]>merged[j]){
//int tem=merged[j];
//merged[j]=merged[i];
//merged[i]=tem;
//		}
//		
//	}
// }
//
// System.out.println(Arrays.toString(merged));
//
//
//
//
//}


