package logic_by_class;

public class palidrone_by_range {
	
	public static boolean ispalidrone(String str) {
		int i=0;
		int j=str.length()-1;
		
		while(i<j) {
			if(str.charAt(i)!=str.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
}
	
	public static void main(String arg[]) {
		String text="samir";
		if(ispalidrone(text)) {
			System.out.println(text+" is palidrone");
		}else {
			System.out.println(text+" is not palidrone");
		}
	}
}