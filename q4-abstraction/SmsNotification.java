// John Fofie JNR | 22494580 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return recipient != null && recipient.matches("\\+?[0-9]{10,15}");
    }

    @Override
    public double getCost() {
        return 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS for " + dateTime + " to " + recipient;
    }
}