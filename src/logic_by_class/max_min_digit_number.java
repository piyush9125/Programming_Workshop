package logic_by_class;
import java.util.Scanner;
public class max_min_digit_number {
	
	public static void main(String args[]) {
		
		
		Scanner hh = new Scanner(System.in);
		
		System.out.println(" enter the digit of number :-  ");
		int n=hh.nextInt();
		
		int max_digit=0;
		int min_digit=9;
		
		while(n>0) {
			int digit=n%10;
			if(digit>max_digit) {
				max_digit=digit;
			}
			if(digit<min_digit) {
				min_digit=digit;
			}
			n/=10;
		}
		
		System.out.println(" max_digit :- "+max_digit);
		System.out.println(" mini_digit :- "+min_digit);
	}

}
