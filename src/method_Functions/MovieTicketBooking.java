package method_Functions;

import java.util.Scanner;

public class MovieTicketBooking {
	double totalPrice , TotalTicketPrice ,Discount = 10 , fee = 120.4; 
	Scanner sc = new Scanner(System.in);
void calculatTicketPrice(int n) {
	totalPrice = fee * n;
	System.out.println("Total Price                    :"+totalPrice);
}
void applyDiscount() {
	TotalTicketPrice = totalPrice - ((totalPrice * Discount)/100);
	System.out.println("Discount                       :"+Discount);
    System.out.println("----------------------------------------------------------------------------");
	System.out.println("Total Price after discount     :"+TotalTicketPrice);
}
	public static void main(String[] args) {
		MovieTicketBooking mv = new MovieTicketBooking();
		int n;
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("                            MOVIE TICKET BOOKING                            ");
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("Movie name                     : Pandu");
        System.out.println("Movie Ticket (per person)      : "+mv.fee);
        System.out.print("Enter the number of tickets    : ");
        n = mv.sc.nextInt();
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("Movie name                     : Pandu");
        mv.calculatTicketPrice(n);
        mv.applyDiscount();
        System.out.println("----------------------------------------------------------------------------");        
	mv.sc.close();
	}

}
