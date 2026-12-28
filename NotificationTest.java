public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // 1. Valid SMS (short)
        service.add(new SmsNotification("0241234567", "DCIT 201 class tomorrow at 8:00 AM."));

        // 2. Valid SMS longer than 160 characters (2 segments = GHS 0.10)
        String longMsg = "Attention all Level 200 Computer Science students: Please be reminded that Assignment 1 must be pushed to your public GitHub repository before Friday at 11:59 PM. Late submissions will not be accepted.";
        service.add(new SmsNotification("0559876543", longMsg));

        // 3. Valid Email
        service.add(new EmailNotification("ama.mensah@st.ug.edu.gh", "Your mid-semester grades have been published on MIS Web."));

        // 4. Valid Push Notification (not Schedulable)
        service.add(new PushNotification("tok_98a76b54c321", "New lecture slides uploaded to Sakai."));

        // 5. Invalid recipient (invalid email without dot after @)
        service.add(new EmailNotification("kwame@ugeduh", "This message should fail validation."));

        System.out.println("--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-30 09:00 AM");
    }
}
