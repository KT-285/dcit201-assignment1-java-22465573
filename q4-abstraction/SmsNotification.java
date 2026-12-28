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
        String number = getRecipient();
        if (number.length() != 10) {
            return false;
        }
        if (number.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < number.length(); i++) {
            if (!Character.isDigit(number.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int segments = length / 160;
        if (length % 160 != 0) {
            segments++;
        }
        if (segments == 0) {
            segments = 1;
        }
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}