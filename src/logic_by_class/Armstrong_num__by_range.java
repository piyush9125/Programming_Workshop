package logic_by_class;

public class Armstrong_num__by_range {

	public static boolean isarmstrong(int num) {
		int c=0,t=0;
		int num1=num,num2=num;
		while(num!=0) {
			int r=num%10;
			c++;
			num/=10;
		}
		
		
		int r=0;
		int s=0;
		while(num1!=0) {
			r=num1%10;
			int i=1;
			int m=1;
			while(i<=c) {
				m=m*r;
				i++;
			}
			
			t=t+m;
			num1/=10;
			
		}
		
		return num2==t;
	}
	
	public static void main(String args[]) {
		int s;
		int e=1000;
		
		for(s=100;s<e;s++) {
			if(isarmstrong(s)) {
				System.out.println(s);
			}
		}
		
		
	}
}
