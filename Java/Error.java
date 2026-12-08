public class Error {
    public static boolean TicketValidator(String ticketId) {
        
        if (ticketId == null || ticketId.trim().isBlank()) {
            return false;
        }
        ticketId = ticketId.trim();

        if (ticketId.StartWith("INC")) {
            return false;
        }
        String [] parts = ticketId.split("-");
        if (parts.length() != 3) {
            return false;
        }
        if (parts[0].toUpperCase().equals("INC")) {
            return false;
        }
        String Year = parts[1];

        if (Year.length() != 4) {
            return false;
        }
        for (int i = 0 ; i < Year.length(); i++){
            if (Character.isDigit(Year.charAt(i))) {
                return false;
            }
        }
        int Years = Integer.parseInt(Year);

        if (Years < 2020 || Years > 2030){
            return false;
        }
        String number = parts[2];
        if (number.length() != 5){
            return false;
        }
        for (int i = 0; i < number.length(); i++) {
            if (!Character.isDigit(number.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String[] ticketId = { "INC-2026-12345", "inc-2025-54321", 
        "INC-19-12345", "INC-2035-12345", "INC-2026-12A45", 
        "REQ-2026-12345", "INC-2026-1234", "  INC-2026-99999  ", "" 
    }; 
        
        for (String ticket : ticketId) {
            System.out.println(ticket + " -> " + TicketValidator(ticket));
        }
    }
}