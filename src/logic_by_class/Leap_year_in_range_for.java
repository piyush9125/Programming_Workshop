package logic_by_class;

import java.util.Scanner;

public class Leap_year_in_range_for {
	
	
	public static boolean isleap(int year) {
		
		if((year%400==0)||(year%4==0 && year%100!=0)){
			return true;
		}
		else {
			return false;
		}
	}
	
	public static void main(String args[]) {
		Scanner aa= new Scanner(System.in);
		System.out.println("enter the starting year :- ");
		int start=aa.nextInt();
		
		System.out.println("enter the ending year :- ");
		int end=aa.nextInt();
		
		for(int i=start;i<=end;i++) {
			if(isleap(i)) {
				System.out.println(i);
			}
		}
	}

}
