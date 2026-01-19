package logical_pp_insta;
// write a program to read String and remove duplicate character from this string

public class remove_duplicate_character_from_String {
	
	public static void main(String args[]) {
		String ss="jhbjdfbdfbkbf";
		
		
//		for(int i=0;i<ss.length();i++) {
//			for(int j=i+1;j<ss.length();j++) {
//				if(ss.charAt(i)==ss.charAt(j)) {
//					ss.charAt(j)=0;
//				}
//				
//			}
//		}
		
		
		
		char k[]=ss.toCharArray();
		for(int i=0;i<k.length;i++) {
			for(int j=i+1;j<k.length;j++) {
				if(k[i]==k[j]) {
					k[j]=' ';
				}
			}
		}
		String unique="";
		
		for(char l : k) {
			if(l!=' ') {
				unique+=l;
			}
		}
		
		System.out.println(unique);
		
	}

}
