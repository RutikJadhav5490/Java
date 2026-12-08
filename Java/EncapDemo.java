public class EncapDemo { 
    public static void main (String[] args) { 
        BankAccount account = 
        new BankAccount("ACC1001", 10000); 
        System.out.println( "Account: " + account.getAccountNumber() ); 
        System.out.println( "Initial Balance: " + account.getBalance() ); 
        
        account.deposit(5000); 
        account.withdraw(3000); 
        account.withdraw(20000); 
        
        System.out.println( "Final Balance: " + account.getBalance() ); 

    } 

} 