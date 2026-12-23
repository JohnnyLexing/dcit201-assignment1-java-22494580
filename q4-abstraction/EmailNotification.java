// John Fofie JNR | 22494580 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        return recipient != null && recipient.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
    }

    @Override
    public double getCost() {
        return 0.02;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email for " + dateTime + " to " + recipient;
    }
}