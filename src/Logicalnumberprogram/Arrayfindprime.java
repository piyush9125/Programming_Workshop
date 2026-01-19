package Logicalnumberprogram;

public class Arrayfindprime {
	
	public static void main(String args[]) {
		
		int a[]= {8,47,97,85,74,2};
		
		
		for(int i=1;i<a.length;i++) {
//			int n=a[i];
			
			int m=2;
			
			while(m<a[i]) {
				if(a[i]%m==0) {
					break;
				}
				m++;
			}
			if(m==a[i]) {
				System.out.println(a[i]+" :prime number ");
			}
		}
	}

}
