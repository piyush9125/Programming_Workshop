package Logicalnumberprogram;

public class AnagramString {
	

	public static boolean isanagram(String d,String f) {
		
		String a=d;
		String b=f;
		int c=0;
		char[] cc=a.toCharArray();
		char[] dd=b.toCharArray();
		
		
		for(int i=0;i<cc.length;i++) {
			for(int j=0;j<dd.length;j++) {
				if(cc[i]==dd[j]) {
					dd[j]=' ';
					c++;
				}
			}
		}
		
		return c==cc.length;
	}
	
	public static void main(String args[]) {
		String a="car";//listen,stilen
		String b="rat";
		
		if(isanagram(a,b)) {
			System.out.println(a+"==="+b+"  : is anagram String");
		}
		else {
			System.out.println(a+"==="+b+"  : is not anagram String");
		}
		
	
	}

}
