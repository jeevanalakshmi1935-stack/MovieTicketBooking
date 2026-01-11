import java.util.Scanner;
class MovieTicketBooking{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to movie ticket booking: ");
		System.out.println("Available movies are: ");
		System.out.println("1.RajaSaab");
		System.out.println("2.Mana Sankaravaraprasad Garu");
		System.out.println("3.Anaganaga Oka Raju");
		System.out.println("4.BhakthaMahashayalaku Vignapthi");
		System.out.println("5.Avatar");
		System.out.println("6.Champion");
		System.out.println("7.Shambala");
		System.out.println("Enter the moviechoice(1-7): ");
		int moviechoice = sc.nextInt();
		String moviename = "";
		switch(moviechoice){
			case 1:
				moviename = "RajaSaab";
				break;
			case 2:
				moviename = "Mana Sankaravaraprasad Garu";
				break;
			case 3:
				moviename = "Anaganaga Oka Raju";
				break;
			case 4:
				moviename = "BhakthaMahashayalaku Vignapthi";
				break;
			
			case 5:
				moviename = "Avatar";
				break;
			case 6:
				moviename = "Champion";
				break;
			case 7:
				moviename = "Shambala";
				break;
			default:
				System.out.println("Invalid moviechoice");
        }
		System.out.println("\n Select the seattype");
		System.out.println("1.Balcony(Rs.350)");
		System.out.println("2.Executive(Rs.250)");
		System.out.println("3.FirstClass(Rs.150)");
        System.out.println("Enter the seat type(1-3): ");
		int seattype = sc.nextInt();
		int priceperticket = 0;
		if (seattype == 1) {
			priceperticket = 350;
		}
        else if(seattype == 2){
			priceperticket = 250;
		}
        else {
			priceperticket = 150;
		}
		System.out.println("\n Enter the numberoftickets required: ");
		int numberoftickets = sc.nextInt();
		int Amount = numberoftickets * priceperticket;
		System.out.println("\n Booking Confirmation");
		System.out.println("Enter the moviename: " +moviename);
		System.out.println("Enter the seattype: " +seattype);
		System.out.println("Enter the numberoftickets : "+numberoftickets);
		System.out.println("Amount : " +Amount);
    }
}		
	
