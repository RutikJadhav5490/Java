public class BankAccount { 
    private String accountNumber; 
    private double balance; 
    
    public BankAccount(String accountNumber, double balance) { 
        this.accountNumber = accountNumber; 
        if (balance >= 0) { 
            this.balance = balance; 
        } 
        else { 
            this.balance = 0; 
        } 
    } 
    public String getAccountNumber() { 
        return accountNumber; 
    }
    public double getBalance() { 
        return balance; 
    } 
    
    public void deposit(double amount) { 
        if (amount > 0) { 
            balance += amount; 
            System.out.println("Deposited: " + amount); 
        } else { 
            System.out.println("Invalid deposit amount"); 
        } 
    } 
    
    public void withdraw(double amount) { 
        if (amount <= 0) { 
            System.out.println("Invalid withdrawal amount"); 
        } 
        else if (amount > balance) { 
            System.out.println("Insufficient balance"); 
        }
        else { 
            balance -= amount; 
            System.out.println("Withdrawn: " + amount); 
        } 
    }
}