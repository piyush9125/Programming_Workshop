package Logicalnumberprogram;

public class triplestfabonacci {
// write program to print triplest fibbonnaci.	
	public static void main(String args[]) {
		int x=0,y=1,z=0,w=0;
		for(int i=0;i<8;i++) {
			z=w+x+y;
			System.out.print(x+" ");
			w=x;
			x=y;
			y=z;
		}
	}

}
