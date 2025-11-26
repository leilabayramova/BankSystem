public class Account {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public Account(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }


    public void setOwnerName(String ownerName) {
        if (ownerName==null || ownerName.isEmpty() ) {
            System.out.println("ERROR: owner name is null or empty");
        } else if (ownerName.length()<3 ) {
            System.out.println("ERROR: owner name is less than 3 characters");
        }

        this.ownerName = ownerName;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber==null || accountNumber.isEmpty()  ) {
            System.out.println("ERROR: account number cannot be empty or null ");
        } else if (accountNumber.length()<4 ) {
            System.out.println("ERROR: account number is less than 4 characters");
        }
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        if (balance<0) {
            System.out.println("ERROR: Balance cannot be negative");
        }
        this.balance = balance;
    }

    public String getAccountNumber() {
        return (accountNumber == null) ? "Unknown" : accountNumber;
    }

    public String getOwnerName() {
        return (ownerName == null) ? "Unknown" : ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount>0) {
            this.balance += amount;
        } else {
            System.out.println("Invalid amount");}
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Not enough balance");
        }
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                '}';
    }
}





