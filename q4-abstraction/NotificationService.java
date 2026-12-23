// John Fofie JNR | 22494580 | Question 4
import java.util.List;

public class NotificationService {
    private int sentCount;

    public String sendNotification(Notification notification) {
        sentCount++;
        return notification.send();
    }

    public double calculateTotalCost(Notification[] notifications) {
        double total = 0.0;
        for (Notification notification : notifications) {
            if (notification != null) {
                total += notification.getCost();
            }
        }
        return total;
    }

    public double calculateTotalCost(List<? extends Notification> notifications) {
        double total = 0.0;
        for (Notification notification : notifications) {
            if (notification != null) {
                total += notification.getCost();
            }
        }
        return total;
    }

    public String scheduleNotification(Schedulable notification, String dateTime) {
        return notification.schedule(dateTime);
    }

    public int getSentCount() {
        return sentCount;
    }
}
