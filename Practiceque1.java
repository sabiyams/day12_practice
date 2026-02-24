import java.util.*;
public class Practiceque1 {
	//method
	public static void billGenerate(int pizza,int puff,int cooldrink) {
		int pizzaprice=100,puffsprize=20,cooldrinkprice=10;
		int total=(pizza*pizzaprice)+(puff*puffsprize)+(cooldrink*cooldrinkprice);
		System.out.println("No of pizzas:" + pizza);
		System.out.println("No of puffs:" + puff);
		System.out.println("No of cooldrinks:" + cooldrink);
		System.out.println("Total price= " + total);
	}
	//main method 
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the no of pizzas bought:");
		int pizza=sc.nextInt();
		System.out.print("Enter the no of puffs bought:");
		int puff=sc.nextInt();
		System.out.print("Enter the no of cool drinks bought:");
		int cooldrink=sc.nextInt();
		billGenerate(pizza,puff,cooldrink);
		sc.close();
	}
}
