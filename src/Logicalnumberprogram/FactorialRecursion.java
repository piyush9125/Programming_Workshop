package Logicalnumberprogram;
import java.util.Scanner;
public class FactorialRecursion {
	
	public static void main(String args[]) {
		
		// factorial and recursion
Scanner nn = new Scanner(System.in);
System.out.println("enter the factorial number : - ");
int n= nn.nextInt();
		int f=1;
		while(n>=1) {
			f=f*n;
			n--;
		}
		System.out.println("factorial : "+f);
	}

}
