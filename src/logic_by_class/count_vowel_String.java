package logic_by_class;

public class count_vowel_String {
// write a program to read a String and check how many vowel character and constant in that String ;
	public static void countvowel(String kk) {
		char s[]=kk.toCharArray();
		char v[]= {'a','e','i','o','u'};
		int vv=0;
		int cc=0;
		
		for(int i=0;i<s.length;i++) {
		boolean istrue=false;
		for(int j=0;j<v.length;j++) {
			if(s[i]==v[j]) {
				istrue=true;
			}
		}
		if(istrue) {
			vv++;
		}
		else {
			cc++;
		}	
		}
		System.out.println("constant : - "+cc);
		System.out.println("vowel  : - "+vv);	
	}
	public static void main(String args[]) {
		String ss="hello";
		String s=ss.toLowerCase();
		countvowel(s);
		
	}

}
