package logic_by_class;

public class prime_by_method {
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
		int num=67;
		if(isprime(num)) {
			System.out.println(num+" is prime number ");
		}
		else {
			System.out.println(num+" is not prime nunber");
		}
	}

}
