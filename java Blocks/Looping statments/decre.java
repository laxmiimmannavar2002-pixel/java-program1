//decremental operators

class decre{
	public static void main(String[]args){
		int a = 5;
		System.out.println(a);
		a = a-- + a;     //post increment
		// 5 + 4 =9
		System.out.println(a);
		
		int i = 7;
		System.out.println(i);
		i = --i + i + --i + --i + i;  //pre increment
		//    6 + 6 + 5  + 4 + 4
		System.out.println(i);
	}
}