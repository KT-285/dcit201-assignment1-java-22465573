// Name: Vern Arthur
// Student ID: 22465573
// Question 4: Abstraction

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
        String token = getRecipient();
        if (token.length() < 12) {
            return false;
        }
        return token.startsWith("tok_");
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}