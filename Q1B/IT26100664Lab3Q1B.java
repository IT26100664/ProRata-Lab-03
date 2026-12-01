import java.util.Scanner;
public class IT26100664Lab3Q1B{

	public static void main(String[] args){
	
	double price,kg,discount,total;
	
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter the price of 1KG of rice:");
	price=input.nextDouble();
	
	System.out.print("Enter the number of kilograms you want to buy:");
	kg=input.nextDouble();
	
	total = price * kg;
	discount= total-(total*10/100);
	
	System.out.println();
	System.out.println("The total amount with 10% discount is:" + discount);
	
	}
}