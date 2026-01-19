package logic_by_class;

public class Greatest_two_number_in_Array {
	
	public static void main(String args[]) {
	
//		it is first way to solve a program
			int aa[]={12,43,53,22,34};
			
			int first=Integer.MIN_VALUE;
			int second=Integer.MIN_VALUE;
			
			
			for(int num:aa){
			    if(num>first){
			       second=first;
			       first=num;
			    }
			    else if(num>second&&num!=first){
			        second=num;
			    }
			}
			System.out.println("first  greatest no : "+first);
			System.out.println("second greatest no : "+second);
			
			
			System.out.println("*******************************************************************************");
//it is second way two solve a program	
			
			int a[]= {57,1,43,23,76,87};
			int n=a.length;
			int firstt=a[n-1];
			int secondd=a[n-2];
			
			for(int i=0;i<a.length;i++) {//for a sorting you can use also this method [Arrays.sort(a);]
				for(int j=i+1;j<a.length;j++) {
					if(a[i]>=a[j]) {
						int tem=a[i];
						a[i]=a[j];
						a[j]=tem;
					}
				}
			}
			System.out.println("first greatest number is: "+firstt);
			System.out.println("second greatest number is: "+secondd);
			

			System.out.println("*******************************************************************************");		
			
		
	}


}
