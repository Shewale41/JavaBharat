
public class Main{

    public static void main(String args[]){
//        BankAccount acc = new BankAccount("Gopal","123rtu");
//        acc.deposit(10000);
//        acc.deposit(5000);
//        acc.withdraw(3000);
//        acc.withdraw(20000);
//        acc.deposit(-500);
//
//        System.out.println(acc.getBalance());

        User user = new User("Gopal","g@gmail.com");
        Admin admin = new Admin("Jagan","jags@g.com");
        Customer customer=new Customer("raghav","rg@gmail.com");

        customer.login();
        admin.manageUsers();
    }
}