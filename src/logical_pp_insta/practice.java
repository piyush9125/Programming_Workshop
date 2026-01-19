package logical_pp_insta;

import java.util.Arrays;
import java.util.Collections;
import java.util.TreeMap;

public class practice {
	
//	we have to give unique output  like (4,7,8,4,7) ans :- 8n like that?
//
//	public static void main(String args[]) {
//	int a[]= {2,4,2,4,6,4,3};
//		
//		for(int i=0;i<a.length;i++) {
//			int c=0;
//			for(int j=0;j<a.length;j++) {
//				if(a[i]==a[j]) {
//					c++;
//				}
//			}
//			if(c==1) {
//				System.out.println(a[i]);
//			}
//			
//			
//			
//			
//		}
	
	
	public static void main(String args[]) {
		
		
		for(int i=1;i<50;i++) {
			int n=2;
			while(n<i) {
				if(i%n==0) {
					break;
				}
				n++;
			}
			if(n==i) {
				System.out.println(n);
			}
		}
	}
		
	}
		
	
	
	
	
	
	
	
	
	
	
	
	
		
	
	
	
	


