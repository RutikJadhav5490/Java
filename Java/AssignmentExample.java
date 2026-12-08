import java.util.Scanner; 
public class TicketInput { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.print("Enter ticket ID: "); 
        String ticketId = scanner.nextLine(); 
        System.out.print("Enter priority: "); 
        int priority = scanner.nextInt(); 
        System.out.println( 
            "Ticket " + ticketId + " has priority P" + priority 
        ); 
    } 
} 

 