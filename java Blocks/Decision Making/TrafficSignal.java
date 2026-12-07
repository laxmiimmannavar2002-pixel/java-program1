//else if


class TrafficSignal{
	public static void main(String[]args){
		String signal = "Yellow";
		if(signal.equals("Red")){
			System.out.println("It's" + signal + "Please stop");
		}else if(signal.equals("Yellow")){
			System.out.println("It's" + signal + "Please wait");
		}else if(signal.equals("Green")){
			System.out.println("It's" + signal + "Please go");
		}else{
			System.out.println("Invalid signal colour");
		}
	}
}