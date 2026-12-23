// John Fofie JNR | 22494580 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return recipient != null && !recipient.trim().isEmpty();
    }

    @Override
    public double getCost() {
        return 0.01;
    }
}
