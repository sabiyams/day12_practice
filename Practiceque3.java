import java.util.*;
public class Practiceque3 {
	//method
	public static String checkPrime(int n) {
		if(n<=1) {
			return "Not Prime Number";
		}
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==2) return "Prime Number";
		else return "Not Prime Number";
	}
	//main method
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(checkPrime(n));
		sc.close();
	}
}
