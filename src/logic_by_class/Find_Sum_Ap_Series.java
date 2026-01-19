package logic_by_class;

public class Find_Sum_Ap_Series {
	
	public static void main(String args[]) {
//	write a program sum of ap series.	
		int a=2,d=3,n=10;
		
		for(int i=0;i<n;i++) {
			int term=a+i*d;
			System.out.print(term+" ");
			
//		a+i*d=2+0*3=2
//			=2+1*3=5
//			=2+2*3=8
//			=2+3*3=11
			
		}
		
		System.out.println();
		int r=2,m=2;
		int nn=10;
		
		for(int i=0;i<n;i++) {
			int term=(int)(m*Math.pow(r, i));
			System.out.print(term+" ");
		}
		
		
		
		
		
	}

}
