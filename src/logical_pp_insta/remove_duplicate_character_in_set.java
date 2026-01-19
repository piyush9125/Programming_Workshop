package logical_pp_insta;
import java.util.Set;
import java.util.TreeSet;
public class remove_duplicate_character_in_set {
	
	
	public static void main(String args[]){
		String input ="ajkfdnfljn";
		Set<Character> kk= new TreeSet<>();

		StringBuffer ss= new StringBuffer();
			for(int i=0;i<input.length();i++){

				if(!kk.contains(input.charAt(i))){
					kk.add(input.charAt(i));
					ss.append(input.charAt(i));


				}


			}

			System.out.println(kk);

			System.out.println("after removing :  " +ss);
	}


	}


