//class NotificationService {
//    private String message;
//    private String type;
//
//    NotificationService(String type, String message) {
//        this.message = message;
//        this.type = type;
//    }
//
//    public String getMessage() { return message; }
//    public String getType() { return type; }
//
//    public void send() {
//        System.out.println("Sending " + getType() + " : " + getMessage());
//    }
//}
//
//class EmailNotification extends NotificationService {
//    @Override
//    public void send() {
//        System.out.println("Connecting to SMTP server...");
//        super.send();
//    }
//}
//
//class SmsNotification extends NotificationService {
//    @Override
//    public void send() {
//        System.out.println("Connecting to SMS Gateway...");
//        super.send();
//    }
//}
//
//class WhatsAppNotification extends NotificationService {
//    @Override
//    public void send() {
//        System.out.println("Connecting to WhatsApp API...");
//        super.send();
//    }
//}