//WAP to find the factorial of a number

import java.util.Scanner;
class Factorial{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the number:");
		int num = sc.nextInt();
		int i = 1;
		int fact = 1;
		do {
			fact = fact*i;
			i++;
		}
		while(i<=num);
		System.out.println("Factorial:" +fact);
	}
}