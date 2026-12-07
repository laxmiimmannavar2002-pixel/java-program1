import java.util.Scanner;
class Input{
 public static void main(String[]args){
	Scanner sc = new Scanner(System.in); 
	System.out.println("Please enter the age");
		int age = sc.nextInt();
		//double marks = sc.nextDouble();
		if(age>=20){ //18>=20  f
System.out.println("You are eligible to apply for exam");	
		System.out.println("Enter you details");
		}else{
			System.out.println("You are not eligible");
		}
    }
}