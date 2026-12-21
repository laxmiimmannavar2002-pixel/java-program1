//Write a program to print tables

import java.util.Scanner;
class Tables{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number:");
		int no = sc.nextInt();
		for(int i=1;i<=10;i++){
			System.out.println(no+"*"+i+"="+(no*i));
		}
	}
}