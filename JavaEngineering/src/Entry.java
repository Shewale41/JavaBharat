import java.util.Objects;

class User2 {
    private int id;
    private String name;

    public User2(int id,String name){
        this.id=id;
        this.name=name;
    }

    @Override
    public String toString(){
        return "User{ id :" + id + " Name :" + name + " }";
    }

    @Override
    public boolean equals(Object obj){

        if(this == obj) return true;

        if(obj == null || getClass() != obj.getClass()) return false;

        User2 user = (User2) obj;

        return this.id == user.id && this.name.equals(user.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id,name);
    }


}

public class Entry{
    public static void main(String[] args){
        User2 user1 = new User2(101,"Ramesh");
        User2 user2 = new User2(101,"Ramesh");

        System.out.println(user1.equals(user2));
        System.out.println(user1);
        System.out.println( user1.hashCode() == user2.hashCode()  );
    }
}


