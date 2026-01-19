package logical_pp_insta;
import java.util.Map;
import java.util.TreeMap;
public class count_frequesy_of_each_charcter {
	
//	write a program to read String and count frequency of character.
	
	public static void main(String args[]) {
		String ss="aaabbfsjjkksslll";
		
		TreeMap<Character,Integer> kk= new TreeMap<>();
		
		for(int i=0;i<ss.length();i++) {
			int c=0;
			for(int j=0;j<ss.length();j++) {
				if(ss.charAt(i)==ss.charAt(j)) {
					c++;
				}
			}
			
			kk.put(ss.charAt(i), c);
			
		}
		
		
//		System.out.println(kk.toString());
		
//		i used advance code for output
		
		
		for(Map.Entry<Character,Integer> l :kk.entrySet()) {
			System.out.println(l.getKey()+ " = "+ l.getValue());
		}
	}

}
