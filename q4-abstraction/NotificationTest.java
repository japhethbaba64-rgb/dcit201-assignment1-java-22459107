// Name: Ayitey Japhet | Student ID: 22459107 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Class is cancelled today."));
        service.add(new SmsNotification("0209876543", "Reminder: exam. ".repeat(12)));
        service.add(new SmsNotification("12345", "This number is wrong."));
        service.add(new EmailNotification("student@ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("student.ug", "Bad address."));
        service.add(new PushNotification("tok_abc123456", "Library closes at 8pm."));
        service.add(new PushNotification("abc", "Bad token."));

        System.out.printf("Total cost: GHS %.2f%n", service.sendAll());
        service.scheduleAll("2027-01-15 09:00");
    }
}
