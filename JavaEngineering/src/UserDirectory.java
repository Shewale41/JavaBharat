import java.util.HashMap;
import java.util.Map;

public class UserDirectory {

    private Map <Integer,String> users = new HashMap<>();
    public void addUser(int id,String name){
        users.put(id,name);
    }
    public String getuser(int id){
        if(!users.containsKey(id)){
            System.out.println("User not found");
            return "User not found";
        }
        return users.get(id);
    }
    public boolean removeUser(int id) {
        if (users.containsKey(id)) {
            users.remove(id);
            return true;
        } else {
            return false;
        }
    }

    public void displayUsers(){
        for(Map.Entry<Integer,String> entry : users.entrySet()){
            System.out.println(entry.getKey() +" "+ entry.getValue());
        }
    }

    public int getTotalUsers(){
        return users.size();
    }


}
