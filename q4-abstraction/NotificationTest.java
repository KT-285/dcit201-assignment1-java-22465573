public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your exam starts at 9am tomorrow."));
        service.add(new EmailNotification("student@ug.edu.gh", "Reminder: assignment due Friday."));
        service.add(new PushNotification("tok_abc123456789", "New grade posted."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));
        service.add(new SmsNotification("0209876543",
            "This is a very long message meant to go past one hundred and sixty characters so that it is split into two billing segments instead of just one segment for the SMS cost calculation."));
        
        double totalCost = service.sendAll();
        System.out.println();
        System.out.println("Total cost: GHS " + totalCost);

        System.out.println();
        service.scheduleAll("2026-12-30 09:00");
    }
}