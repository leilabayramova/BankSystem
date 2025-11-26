public class MortgageAccount extends Account {

    public MortgageAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    public void addMonthlyFee() {
        double newBalance = getBalance() - 10; // subtract fee
        setBalance(newBalance);

        if (getBalance() < 0) {
            System.out.println("Warning: Mortgage balance became negative!");
 }
}
}