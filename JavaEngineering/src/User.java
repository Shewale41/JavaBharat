public class User {

    String name;
    String email;

    User() {
        name = "Unknown";
        email = "Not provided";
    }

    User(String name) {
        this.name = name;
        this.email = "Not provided";
    }

    User(String name, String email) {
        this.name = name;
        this.email = email;
    }

}