public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        ama.deposit(1000.00);
        kwame.deposit(500.00);

        System.out.println("--- Initial Wallets ---");
        System.out.println(ama);
        System.out.println(kwame);

        System.out.println("\n--- Deposits ---");
        System.out.println("Valid deposit (+500): " + ama.deposit(500.00));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.00));

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100.00, "0000"));
        System.out.println("Valid withdrawal (200): " + ama.withdraw(200.00, "1234"));

        System.out.println("\n--- Transfer ---");
        System.out.println("Ama transfers 300 to Kwame: " + ama.transfer(kwame, 300.00, "1234"));

        System.out.println("\n--- Balance & Limit Checks ---");
        System.out.println("Over-balance withdrawal (5000): " + kwame.withdraw(5000.00, "4321"));

        ama.deposit(5000.00);
        System.out.println("Over daily limit withdrawal (4800): " + ama.withdraw(4800.00, "1234"));

        System.out.println("\n--- PIN Change ---");
        System.out.println("Change PIN (1234 -> 5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with old PIN: " + ama.withdraw(50.00, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(50.00, "5678"));

        System.out.println("\n--- Invalid Phone Test ---");
        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi Mensah", "241234567", "1111");
            System.out.println("Created invalid wallet: " + badWallet.getMaskedPhone());
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("\n--- Final Wallets ---");
        System.out.println(ama);
        System.out.println(kwame);
    }
}
