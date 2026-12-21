//incremental operators

class incre{
	public static void main(String[]args){
		int a = 5;
		System.out.println(a);
		a = a++ + a;     //post increment
		System.out.println(a);
		
		int i = 7;
		System.out.println(i);
		i = ++i + i + ++i + ++i + i;  //pre increment
		//    8  + 8 + 9  + 10 + 10
		System.out.println(i);
	}
}