package logic_by_class;
import java.util.Scanner;
public class Fibonacci_upto_nTERM {
	
	public static void Fibonnaci(int n) {
		int x=0,y=1,z=0;
		for(int i=0;i<n;i++) {
		System.out.print(x+" ");
			z=x+y;
			x=y;
			y=z;
		}
		
	}
	
	public static void main(String args[]) {
		
		Scanner aa= new Scanner(System.in);
		System.out.println("enter the n term");
		int hh=aa.nextInt();
		Fibonnaci(hh);
		}
		
		
		}
			
		


