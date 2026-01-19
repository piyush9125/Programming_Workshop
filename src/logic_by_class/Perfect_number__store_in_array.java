package logic_by_class;
import java.util.Arrays;
import java.util.Scanner;
public class Perfect_number__store_in_array {

	
	public static int [] perfectnumber(int n) {
		
		int i;
		int c=0;
		
		int arr[]=new int[n];
		
		for(i=1;i<=n;i++) {
			if(n%i==0) {
				arr[c]=i;
				c++;
			}
		}
		
//		for(i=1;i<c;i++) {
//			System.out.println(arr[i]);
//		}
		return arr;
	}
	
	public static void main(String arg[]) {
		Scanner hh=new Scanner(System.in);
		
		System.out.println("enter the perfect number : -");
		int h=hh.nextInt();
		int a[]=perfectnumber(h);
		
		int c=0;
        System.out.println(" total length of number  :- "+a.length);
		System.out.println(" first Array is : -"+Arrays.toString(a));// i have printed for id
		
		for(int i=0;i<a.length-1;i++) {//we used c variable for decide array length because i have no proper length of array.
			if(a[i]!=0) {
				c++;
			}
		}
		
		
		int b[]= new int[c];
		
		for(int i=0;i<c;i++) {
			b[i]=a[i];
		}
		System.out.println("printed by used forEach: -");
		for(int bb:b) {
		System.out.print(bb+ " ");
		}
		System.out.println(" ");
		
		System.out.println("second Array is : -"+Arrays.toString(b));
		
	}
	
}
