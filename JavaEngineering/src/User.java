class Address{
    String city;
    String state;
}
class User  {
    private String name;
    private String email;
    Address address;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    User(Address address){
        this.address=address;
    }

    protected String getName(){
        return this.name;
    }

    public void login() {
        System.out.println(name + " (" + email + ") is logging in.");
    }
}

class Admin extends User {

    Admin(String name, String email) {
        super(name, email);   // calls User constructor
    }

    public void manageUsers() {
        System.out.println("Admin "+  getName() +  " is managing users.");
    }

    @Override
    public void login(){
        System.out.println("Admin :"+ getName() + "is logged in");
    }

}

class Customer extends User{
    Customer(String name,String email){
        super(name,email);
    }
    @Override
    public void login()
    {
        System.out.println("User :"+ getName() + "is logged in");
    }
}