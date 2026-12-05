import java.util.Set;
import java.util.HashSet;


public class EmailRegistry {
    private Set<String> emails = new HashSet<>();

    public boolean emailExists (String email){
        return emails.contains(email);
    }
    public void removeEmail(String email){
        if(!emails.contains(email)){
            System.out.print("Email doesnt exist");
            return;
        }
        emails.remove(email);
    }
    public void displayEmails(){
        for(String email : emails){
            System.out.println(email + " ");
        }
    }
    public boolean addEmail(String email){
        return emails.add(email);
    }

}
