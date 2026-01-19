package logic_by_class;

public class prime_by_range {

	public static boolean isprime(int prime) {
		int n=2;
		while(n<prime){
			if(prime%n==0) {
				break;
			}
			n++;
		}
	return n==prime;
	}
	
	public static void main(String args[]) {
		int i=2;
		int j=50;
		for(i=2;i<j;i++) {
		if(isprime(i)) {
			System.out.println(i+" is prime number ");
		}
		else {
			System.out.println(i+" is not prime nunber");
		}
		}
	}
}
