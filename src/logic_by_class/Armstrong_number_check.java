package logic_by_class;

import java.util.Scanner;

public class Armstrong_number_check {
	
	public static boolean isarmstrong(int num) {
		int c=0,total=0;
		int num1=num;
		int num2=num;
		while(num!=0) {
			int r=num%10;
			c++;
			num/=10;
		}
		
		int f=0;
		int r=0;
		while(num1!=0) {
			r=num1%10;
			int i=1;
			int s=1;
			while(i<=c) {
				s=s*r;
				i++;
			}
			total=total+s;
			num1/=10;
		}
		return total==num2;
	}
	
	public static void main(String args[]) {
		Scanner hh= new Scanner(System.in);
		System.out.println("enter the number :- ");
		int n=hh.nextInt();
		if(isarmstrong(n)) {
			System.out.println(n+" is armstrong number ");
		}
		else {
			System.out.println(n+" is not armstrong number" );
		}
		
	}


}
