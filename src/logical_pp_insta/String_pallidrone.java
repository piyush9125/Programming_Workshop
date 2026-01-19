package logical_pp_insta;
//write a program to check string is palidrone or not?
public class String_pallidrone {
	
	public static void main(String args[]) {
		String ss="madam";
		
		String dom="";
		
		
		for(int i=ss.length()-1;i>=0;i--) {
			dom+=ss.charAt(i);
		}
		if(ss.equals(dom)) {
			System.out.println("it is palidrone String ");
		}
		else {
			System.out.println("it is not palidrone String ");
		}

}}
