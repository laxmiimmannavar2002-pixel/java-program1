//Mobile battery charging
import java.util.Scanner;
class Battery{
	public static void main(String[]args){
		int bat =  sc.nextInt();
		while(bat<=100){
			System.out.println("Battery:"+bat+"%");
			// bat = bat + 20;
			bat++;
		}
        System.out.println("battery fully charged");
	}
}