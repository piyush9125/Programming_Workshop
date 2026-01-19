package logic_by_class;

public class ZERO_with_end_of_arrays {
	
	public static int [] isarray(int a[]) {
		int pos=0;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				a[pos]=a[i];
				pos++;
			}
		}
		
		
		while(pos<a.length) {
			a[pos]=0;
			pos++;
		}
		
		return a;
	}
	
	public static void main(String args[]) {
		int a[]= {0,32,0,45,32,0,87,0};
		
		int result[]=isarray(a);
		System.out.println("zero to the end with arrays : -");
		for(int HH :result) {
			System.out.print(HH+" ");
		}
	}

}
