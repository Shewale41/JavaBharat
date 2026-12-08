public class InsufficientBalanceException extends RuntimeException{

    public InsufficientBalanceException(String message){
        super(message);
    }
}

class BankAccount1{
    private String accountHolder;
    private double balance;

    public BankAccount1(String accountHolder,double accountBalance){
        this.accountHolder=accountHolder;

        if(accountBalance <=0){
            throw new IllegalArgumentException("Invalid balance man");
        }

        this.balance=accountBalance;
    }

    public double getBalance(){
        return this.balance;
    }

    public String getAccountHolder(){
        return this.accountHolder;
    }

    public void deposit(double amount) {

        if(amount <= 0 ){
            throw new IllegalArgumentException("Invalid amount man");
       }
        balance+=amount;
        System.out.println("Deposited: $" + amount);
    }

    public void withdrawn(double amount){
        if(amount <= 0 ){
            throw new IllegalArgumentException("Invalid amount man");
        }

        if(amount > balance){
            throw new InsufficientBalanceException("Balance is :" + balance + "Your asking amount :"+ amount);
        }

        balance-=amount;
        System.out.println("Withdrawn: $" + amount);
        System.out.println("Balance :" + balance);
    }

}

class MainY {

    public static void main(String[] args) {

        // Create an account with $100
        BankAccount1 account = new BankAccount1("Alice", 100.0);

        try {
            account.deposit(50.0);
            System.out.println("Current Balance: $" + account.getBalance());
        } catch (IllegalArgumentException e) {

            System.out.println("Error in Deposit: " + e.getMessage());
        } finally {

            System.out.println("Transaction processing completed");
        }

        System.out.println("\n--- Test 2: Normal Withdraw ---");
        try {
            account.withdrawn(30.0);
            System.out.println("Current Balance: $" + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Error in Withdraw (Invalid Amount): " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            // This catches the SPECIFIC custom exception
            System.out.println("Account Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction processing completed");
        }

        System.out.println("\n--- Test 2: Normal Withdraw ---");
        try {
            account.withdrawn(30.0);
            System.out.println("Current Balance: $" + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Error in Withdraw (Invalid Amount): " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            // This catches the SPECIFIC custom exception
            System.out.println("Account Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction processing completed");
        }

    }
}