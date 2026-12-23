// John Fofie JNR | 22494580 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        SmsNotification sms = new SmsNotification("+233501234567", "Your transfer was successful.");
        EmailNotification email = new EmailNotification("student@example.com", "Welcome to DCIT 201.");
        PushNotification push = new PushNotification("device-123", "You have a new message.");

        Notification[] notifications = { sms, email, push };

        for (Notification notification : notifications) {
            System.out.println(service.sendNotification(notification));
        }

        System.out.println(sms.schedule("2026-12-24 09:00"));
        System.out.println(email.schedule("2026-12-24 10:30"));
        System.out.printf("Total cost: GHS %.2f%n", service.calculateTotalCost(notifications));
        System.out.println("Sent notifications: " + service.getSentCount());
    }
}
