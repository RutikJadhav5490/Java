public class ArithmeticExceptionDemo { 
    public static void main(String[] args) { 
        int totalExpense = 50000; 
        int numberOfMonths = 0; 
        try { 
            int average = totalExpense / numberOfMonths; 
            System.out.println("Average Monthly Spending: " + average); 
        } catch (ArithmeticException e) { 
            System.out.println("Months cannot be zero."); 
        } 
        System.out.println("Program continues running..."); 
    } 
}