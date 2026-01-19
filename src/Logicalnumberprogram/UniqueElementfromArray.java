package Logicalnumberprogram;

public class UniqueElementfromArray {
	public static void main(String args[]) {
		
		
		int a[]= {1,24,5,6,3,6,32,6,3,7,8,9};
		System.out.print("unique element: ");
		for(int i=0;i<a.length;i++) {
			int cnt=0;
			for(int j=0;j<a.length;j++) {
				if(a[j]==a[i]) {
					cnt++;
				}
			}
			if(cnt==1) {
				System.out.print(a[i]+" ");
			}
		}
	}

}
