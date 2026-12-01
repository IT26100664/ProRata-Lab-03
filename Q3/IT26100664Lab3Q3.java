import java.util.Scanner;
public class IT26100664Lab3Q3{

	public static void main(String[] args){
	
	int amount,count5000,count1000,count500,count200,count100,count50,count20,count10,count5,count2,count1;
	
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter the rupee amount:");
	amount=input.nextInt();
	
	count5000 = amount / 5000;  //0
	amount = amount % 5000;  //100
	
	count1000 = amount / 1000;
	amount = amount % 1000;
	
	count500 = amount / 500;
	amount = amount % 500;
	
	count200 = amount / 200;
	amount = amount % 200;
	
	count100 = amount / 100;
	amount = amount % 100;
	
	count50 = amount / 50;
	amount = amount % 50;
	
	count20 = amount / 20;
	amount = amount % 20;
	
	count10 = amount / 10;
	amount = amount % 10;
	
	count5 = amount / 5;
	amount = amount % 5;
	
	count2 = amount / 2;
	amount = amount % 2;
	
	count1 = amount / 1;
	amount = amount % 1;
	
	System.out.println();
	System.out.println("5000 Notes - " + count5000);
	System.out.println("1000 Notes - " + count1000);
	System.out.println("500 Notes - " + count500);
	System.out.println("200 Notes - " + count200);
	System.out.println("100 Notes - " + count100);
	System.out.println("50 Notes - " + count50);
	System.out.println("20 Notes - " + count20);
	System.out.println("10 Notes - " + count10);
	System.out.println("05 Notes - " + count5);
	System.out.println("02 Notes - " + count2);
	System.out.println("01 Notes - " + count1);

	}
}