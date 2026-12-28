public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return this.recipient;
    }

    public String getMessage() {
        return this.message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("[%s] FAILED: Invalid recipient (%s)", getChannel(), this.recipient);
        }

        String preview = this.message.length() > 30
                ? this.message.substring(0, 30) + "..."
                : this.message;

        return String.format("[%s] Sent to %s: \"%s\" (Cost: GHS %.2f)",
                getChannel(), this.recipient, preview, getCost());
    }
}
