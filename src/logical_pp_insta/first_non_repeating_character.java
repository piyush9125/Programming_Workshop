package logical_pp_insta;


//write a program to read string to find non-repeating character print?
public class first_non_repeating_character {
	
	public static void main(String args[]) {
		
		String ss="aaaabbbbsccccfff";
		
		for(int i=0;i<ss.length();i++) {
			int c=0;
			for(int j=0;j<ss.length();j++){
				if(ss.charAt(i)==ss.charAt(j)) {
					c++;
				}
			}
			
			if(c==1) {
				System.out.println(ss.charAt(i));
			
			}
		}
		
		
		
		
	}

}
