abstract class Notifications {
    private String message;
    Notifications(String message){
        this.message=message;
    }

    String getMessage(){
        return this.message;
    }
    abstract void send();
}

class EmailNotification extends Notifications{
    EmailNotification(String message){
        super(message);
    }
    @Override
    void send() {
        System.out.println(" message from EMail Service : " + getMessage());
    }
}

class SmsNotification extends Notifications{
    SmsNotification(String message){
        super(message);
    }
    @Override
    void send() {
        System.out.println(" message from  SmsNotification Service : " + getMessage());
    }
}


