package RailwayReservation;
import java.util.*;
public class MainClass {
	public static void main(String[] args) {
		boolean loop=true;
		while(loop) {
			System.out.println("\nChoose any one\n1. Book Ticket\n2. Cancel Ticket"+"\n3. Display Confirmed List\n4. Display RAC List\n5. Display Waiting List\n6. Exit");
			Scanner s=new Scanner(System.in);
			int n=s.nextInt();
			switch(n) {
			case 1:
			{
				System.out.println("Enter name : ");
				String name = s.next();
				System.out.println("Enter age : ");
				int age = s.nextInt();
				System.out.println("Enter berth (U,M,L): ");
				char preference = s.next().charAt(0);
				if(preference == 'U' || preference == 'M' || preference == 'L')
					TicketBooking.bookTicket(new Passenger(name,age,preference));
				else
					System.out.println("Invalid berth");
				break;
			}
			
			case 2:
			{
				System.out.println("Enter your Ticket id : ");
				int id = s.nextInt();
				System.out.println(TicketCanceling.canceling(id));
				break;
			}
			
			case 3:
			{
				TicketBooking.displayConfirmed();
				break;
			}
			
			case 4:
			{
				TicketBooking.displayRAC();
				break;
			}
			
			case 5:
			{
				TicketBooking.displayWaiting();
				break;
			}
			
			case 6:
			{
				System.out.println("\tThank you!");
				s.close();
				loop=false;
				break;
			}
		}
	}
	}
}
