class Theater{
	public static void main(String[]args){
		int ticket = 12;
		int ticketPrice;
		if(ticket<2){
			ticketPrice = 500;
			int amt = ticket*ticketPrice;
			System.out.println("No. of tickets needed:"+ticket);
			System.out.println("Total price:"+ amt +"rs");
		}else if(ticket<5){
			ticketPrice = 400;
			int amt = ticket*ticketPrice;
			System.out.println("No. of tickets needed:"+ticket);
			System.out.println("Total price:"+ amt +"rs");
		}else if(ticket<10){
			ticketPrice = 300;
			int amt = ticket*ticketPrice;
			System.out.println("No. of tickets needed:"+ticket);
			System.out.println("Total price:"+ amt +"rs");
		}else{
			ticketPrice = 200;
			int amt = ticket*ticketPrice;
			System.out.println("No. of tickets needed:"+ticket);
			System.out.println("Total price:"+ amt +"rs");
		}
	}
}