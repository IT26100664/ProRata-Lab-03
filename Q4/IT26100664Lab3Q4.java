import java.util.Scanner;

public class IT26100664Lab3Q4{
	
	public static void main(String[] args){
		
		String number;
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter a five digit number:");
		number=input.next();
		
		System.out.println(number.charAt(0) +" "+ number.charAt(1) +" "+ number.charAt(2) +" "+ number.charAt(3) +" "+ number.charAt(4));
		
	}
}