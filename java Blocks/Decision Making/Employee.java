//Employee Login 

import java.util.Scanner;
class Employee{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee ID:");
		String empID = sc.nextLine();  //sc.next();
		
		System.out.println("Enter Department:");
		String department = sc.next();  
		
		if(empID.equals("EMP101")){   
			if(department.equals("Testing")){
				System.out.println("Welcome to Testing Department");
				System.out.println("Access granted");
			}else if(department.equals("Development")){
				System.out.println("Welcome to Development Department");
				System.out.println("Access granted");
			}else if(department.equals("HR")){
				System.out.println("Welcome to HR Department");
				System.out.println("Access granted");
			}else{
				System.out.println("Department not recognized");
			}
			
		}else{
			System.out.println("Invalid Employee ID");
		}
	}
}