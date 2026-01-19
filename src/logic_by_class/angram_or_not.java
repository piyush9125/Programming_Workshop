package logic_by_class;

public class angram_or_not {
	
//write a program to check two String is anagram or not
	
	public static boolean isanagram(String st1,String st2) {
		char s1[]=st1.toCharArray();
		char s2[]=st2.toCharArray();
		
		if(s1.length==s2.length) {
			int c=0;
			for(int i=0;i<s1.length;i++) {
				for(int j=0;j<s2.length;j++) {
					if(s1[i]==s2[j]) {
						s2[j]=' ';
						c++;
						break;
						
					}
				}
			}
			return c==s1.length;
		}
		
		return false;
	}
	
	public static void main(String args[]) {
		String ss1="evil";
		String ss2="liel";
		
		if(isanagram(ss1, ss2)) {
			System.out.println("yes it is anagram String");
		}
		else {
			System.out.println("not it is not anagram String");
		}
	}

}
