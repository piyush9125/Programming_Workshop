package logic_by_class;

import java.util.Scanner;

public class Positive_or_negative_by_Array {
	
//	 you have array of number check the array it has positive number or negative number
		
		
		public static void  ischecker(int n){
			if(n>0) {
				System.out.println(n+" :- positive");
			}
			else if(n<0) {
				System.out.println(n+" :- negative");
			}
			else {
				System.out.println(n+" :- zeros");
			}
		}
		
		
		public static void main(String args[]) {
			
			Scanner ss= new Scanner(System.in);
			
		
//			define size of array
			System.out.println("enter the size of array:- ");
			int size=ss.nextInt();
			
			
			int a[]= new int[size];
			System.out.println("enter "+size+" array :- ");
			for(int i=0;i<a.length;i++) {
				a[i]=ss.nextInt();
			}
			
			for(int kk: a) {
				ischecker(kk);
			}
		}
}


