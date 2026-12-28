// Name: Vern Arthur
// Student ID: 22465573
// Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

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
            return "Failed to send: invalid recipient " + recipient;
        }

        String shortMessage;
        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        } else {
            shortMessage = message;
        }

        return "[" + getChannel() + "] To: " + recipient + " | Message: " + shortMessage + " | Cost: GHS " + getCost();
    }
}