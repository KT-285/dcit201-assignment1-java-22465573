// Name: Vern Arthur
// Student ID: 22465573
// Question 1: Encapsulation - Test

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("Valid deposit of 1000: " + wallet1.deposit(1000));
        System.out.println("Invalid deposit of -50: " + wallet1.deposit(-50));

        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(100, "0000"));

        System.out.println("Successful withdrawal of 200: " + wallet1.withdraw(200, "1234"));

        System.out.println("Transfer of 300 from wallet1 to wallet2: " + wallet1.transfer(wallet2, 300, "1234"));

        System.out.println("Withdrawal larger than balance (5000): " + wallet1.withdraw(5000, "1234"));

        System.out.println("Withdrawal that breaks daily limit (4800): " + wallet1.withdraw(4800, "1234"));

        System.out.println("Change PIN with correct old PIN: " + wallet1.changePin("1234", "5678"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Bad Wallet", "123456", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println("\nFinal wallet states:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}