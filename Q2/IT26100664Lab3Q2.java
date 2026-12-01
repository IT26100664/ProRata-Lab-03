import java.util.Scanner;
public class IT26100664Lab3Q2{

	public static void main(String[] args){
	
	double salary,othour,ohrate,OTAmount,Totalsalary;
	
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter the monthly salary:");
	salary=input.nextDouble();
	
	System.out.print("Enter the number of OT hour:");
	othour=input.nextDouble();
	
	System.out.print("Enter the OT hourly rate:");
	ohrate=input.nextDouble();
	
	OTAmount = othour * ohrate;
	Totalsalary = salary + OTAmount;
	
	System.out.println();
	System.out.println("The total salary include OT is:" + Totalsalary);
	
	}
}