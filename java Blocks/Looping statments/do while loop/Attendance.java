//WAP to demonstrate do-while
import java.util.Scanner;
class Attendance{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		int attendance;
		
		do{
			System.out.print("Enter the student name:");
			String name = sc.next();
			System.out.println("Enter 1 for present,o to stop");
			attendance = sc.nextInt();
			if(attendance == 1){
				System.out.println("Student present");
			}
		}
while(attendance!=0);
System.out.println("attendance completed");
	}
}