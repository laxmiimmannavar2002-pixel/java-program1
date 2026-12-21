//WAP to print the odd numbers from 1 to 20

class Odd{
	public static void main(String[]args){
		for(int i=1;i<=20;i++){
			if(i%2 != 0){         //(i%2==1)
				System.out.println(i);
			}
		}
	}
}