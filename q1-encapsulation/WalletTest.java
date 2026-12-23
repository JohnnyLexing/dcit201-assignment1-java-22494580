// John Fofie JNR | 22494580 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet("0241234567", "1234", 500.0);
        MoMoWallet recipient = new MoMoWallet("0557654321", "4321");

        System.out.println("Initial balance: GHS " + wallet.getBalance("1234"));
        System.out.println("Deposit successful: " + wallet.deposit(200.0));
        System.out.println("Balance after deposit: GHS " + wallet.getBalance("1234"));
        System.out.println("Wrong-PIN withdrawal successful: " + wallet.withdraw(50.0, "0000"));
        System.out.println("Withdrawal successful: " + wallet.withdraw(100.0, "1234"));
        System.out.println("Transfer successful: " + wallet.transfer(recipient, 150.0, "1234"));
        System.out.println("Sender balance: GHS " + wallet.getBalance("1234"));
        System.out.println("Recipient balance: GHS " + recipient.getBalance("4321"));
        System.out.println("Transaction count: " + wallet.getTransactionCount());
        System.out.println("Daily total: GHS " + wallet.getDailyTotal());
        System.out.println("PIN change successful: " + wallet.changePin("1234", "9876"));
    }
}