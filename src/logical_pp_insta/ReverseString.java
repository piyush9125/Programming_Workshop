package logical_pp_insta;
// write a String to reverse this sTring without using reversing method()?
public class ReverseString {
	
	public static void main(String args[]) {
		
		String ss="hello";
		
		String rev="";
		
		for(int i=ss.length()-1;i>=0;i--) {
			rev+=ss.charAt(i);
		}
		
		System.out.println("after reversing String : "+rev);
	}

}
