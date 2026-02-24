import java.util.*;
public class Practiceque2 {
	//method
	public static String checkPalidrome(int n) {
		if(n<0) {
			return "Invalid input";
		}
		int original=n;
		int rev=0;
		while(n>0) {
			int digit=n%10;
			rev=(rev*10)+digit;
			n/=10;
		}
		if(original==rev) return "Palindrome";
		else return "Not a Palidrome";
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(checkPalidrome(n));
		sc.close();
	}
}
