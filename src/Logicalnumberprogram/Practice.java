package Logicalnumberprogram;

public class Practice {
	public static void main(String args[]) {
		

        int a[]= {1,57,1,5,2,8,7,57,2,2};
        
        for(int i=0;i<a.length;i++) {
        	int cnt=0;
        	for(int j=0;j<a.length;j++) {
        		if(a[j]==a[i]) {
        			cnt++;
        		}
        	}
        	
        	if(cnt==1) {
        		System.out.println(a[i]+" ");
        	}
        }

		
	
	}
}
