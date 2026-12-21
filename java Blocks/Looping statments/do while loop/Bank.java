//WAP to to check the bank deposite system
import java.util.Scanner;
class Bank{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		double balance = 1000.0;
		double deposit;
		boolean choice;
		
		do{
			System.out.print("Enter the deposit amount:");
			deposit = sc.nextDouble();
			
			balance = balance + deposit;
			System.out.println("Updated Balance:"+ balance);
			System.out.print("Do you want to deposit again? true/false:");
			choice = sc.nextBoolean();
		}
		while(choice == true);
		System.out.println("Final Balance:"+ balance);
	}
}