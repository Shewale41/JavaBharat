public class BankAccount {
    private String accountHolder;
    private final String accountNumber;
    private double balance;

    BankAccount(String accountHolder,String accountNumber){
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        balance=0;
    }

    public String getAccountHolder(){
        return accountHolder;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public boolean deposit(double amount){
        if(amount <=0 ){
            System.out.println("Inlaid amount man");
            return false;//transaction not successfull
        }
        balance+=amount;
        return true;
    }

    public boolean withdraw(double amount){
        if(amount<=0 || amount > balance){
            System.out.println("Invalid withdraw amount");
            return false;
        }
        balance-=amount;
        return true;
    }

    public double getBalance(){
        return balance;
    }

    public void displayAccDetails(){
        System.out.println("acc name : "+accountHolder + "accNumber : "+accountNumber+" balance :" + balance);
    }
}
