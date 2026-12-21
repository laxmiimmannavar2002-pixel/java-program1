//nested if-else
//A user wants to withdraw money from an ATM

import java.util.Scanner;
public class ATM{
	public static void main(String[]args){
Scanner sc = new Scanner(System.in);
System.out.print("Is your account active? (true/false):");
		boolean accountActive = sc.nextBoolean();
System.out.print("Enter your account balance:");
		double balance = sc.nextDouble();
System.out.print("Enter withdraw amount:");
		double withdraw = sc.nextDouble();
System.out.print("Enter your daily withdrawal limit:");
		double dailyLimit = sc.nextDouble();
		
		if(accountActive){
			if(balance>= withdraw){
				if(withdraw <= dailyLimit){
					System.out.println("Withdrawal Successful");
					balance = balance - withdraw;
					System.out.println("Remaining balance:"+ balance);
				}else{
					System.out.println("Daily limit exceeded");
				}
			}else{
				System.out.println("Insufficient Balance");
			}
		}else{
			System.out.println("Account is inactive");
		}
	}
}