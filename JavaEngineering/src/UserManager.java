import java.util.*;

public class UserManager {
    private List<String> users = new ArrayList<>();

    void addUser(String name){
        if(!users.isEmpty() && users.contains(name)) {
            System.out.println("User already exists");
            return;
        }
        if(name.trim().length() == 0 ) {
            System.out.println("Username is present");
            return;
        }
        users.add(name);
    }

    String getUser(int index){
        if( index < 0  ||index >= users.size()){
            System.out.println("Index is out of bounds");
            return "Error with index";
        }
        return users.get(index);
    }

    void removeUser(String name){
        if(!users.contains(name)){
            System.out.println("User inst here to delete");
            return;
        }
        users.remove(name);
    }

    void updateUser(int index,String newName){
        if(index > users.size()){
            System.out.println("Index is out of bounds");
            return;
        }
        users.set(index,newName);
    }

   boolean searchUser(String name){
        if(users.contains(name)){
            return true;
        }
        return false;
   }

   void displayUsers(){
        for(String name : users){
            System.out.print(name +" ");
        }
   }

}
