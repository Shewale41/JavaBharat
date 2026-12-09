public class GenericClasses <T> {
    private String message;
    private int statusCode;
    private T data;

    public void setValue(T data){
        this.data = data;
    }

    public T getValue(){
        return data;
    }

}

class Temp {
    public static void main(String args[]){
        GenericClasses<String> g1 = new GenericClasses<>();
        g1.setValue("Gadbad hogayi ");
        GenericClasses<Integer> g2 = new GenericClasses<>();
        g2.setValue(34);
        String G1 = g1.getValue();
        int G2 = g2.getValue();
        System.out.println(G1 + "    " + G2);
    }
}