package logic_by_class;
import java.util.HashSet;


public class Practice_logical_concept {

public static void ismissing(int a[]) {
	
	int max=Integer.MIN_VALUE;
	
	
//	we set max value
	for(int i=0;i<a.length;i++) {
		if(a[i]>max) {
			max=a[i];
		}
	}
	
//we stored data from that array.
	
	HashSet<Integer> gg= new HashSet<>();
	
	for(int i=0;i<a.length;i++) {
		gg.add(a[i]);
	}
	
//	
	for(int i=1;i<max;i++) {
		if(!gg.contains(i)) {
			System.out.println(i+" is not there ");
		}
		else {
			System.out.println(i+" ");
		}
	}
	
	
}

public static void main(String args[]) {
	int a[]= {1,3,5,6,9};
	
	ismissing(a);
	
}
}