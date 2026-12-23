// John Fofie JNR | 22494580 | Question 4
public abstract class Notification {
    protected String recipient;
    protected String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Notification rejected: invalid recipient";
        }
        return "Sending " + getChannel() + " notification to " + recipient + ": " + message;
    }

    @Override
    public String toString() {
        return getChannel() + " notification for " + recipient;
    }
}