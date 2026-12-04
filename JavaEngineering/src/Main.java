public class Main{
    public static void main(String args[]){
        Notifications notifications = new EmailNotification("Email is expired");
        Notifications notifications1 = new SmsNotification("sms for mr chamar");

        notifications.send();
        notifications1.send();

    }
}
