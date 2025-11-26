import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account[] accounts = new Account[100];


        int choice;
        while (true) {
            System.out.println();
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Run special action");
            System.out.println("5. Show account info");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) {
                System.out.println("STOP");
                break;
            }

            switch (choice) {
                case 1: {
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    System.out.print("Enter owner name: ");
                    String owner = sc.nextLine();

                    System.out.print("Enter starting balance: ");
                    double bal = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Select account type:");
                    System.out.println("1 = LoanAccount");
                    System.out.println("2 = DepositAccount");
                    System.out.println("3 = MortgageAccount");
                    int type = sc.nextInt();
                    sc.nextLine();

                    Account newAcc = null;

                    switch (type) {
                        case 1 -> newAcc = new LoanAccount(accNum, owner, bal);
                        case 2 -> newAcc = new DepositAccount(accNum, owner, bal);
                        case 3 -> newAcc = new MortgageAccount(accNum, owner, bal);
                        default -> System.out.println("Invalid account type!");
                    }

                    if (newAcc != null) {
                        for (int i = 0; i < accounts.length; i++) {
                            if (accounts[i] == null) {
                                accounts[i] = newAcc;
                                System.out.println("Account created successfully!");
                                break;
                            }
                        }
                    }
                    break;
                }
                case 2: {
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    Account acc = findAccount(accounts, accNum);

                    if (acc == null) {
                        System.out.println("Account not found");
                    } else {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();

                        acc.deposit(amt);
                        System.out.println("Deposit successful");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    Account acc = findAccount (accounts, accNum);

                    if (acc == null) {
                        System.out.println("Account not found");
                    } else {
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();

                        acc.withdraw(amt);
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    Account acc = findAccount(accounts, accNum);

                    if (acc == null) {
                        System.out.println("Account not found");
                        break;
                    }


                    if (acc instanceof LoanAccount) {
                        ((LoanAccount) acc).chargeInterest();
                        System.out.println("Interest charged!");
                    } else if (acc instanceof DepositAccount) {
                        ((DepositAccount) acc).addMonthlyBonus();
                        System.out.println("Bonus added!");
                    } else if (acc instanceof MortgageAccount) {
                        ((MortgageAccount) acc).addMonthlyFee();
                        System.out.println("Fee applied!");
                    }
                    break;
                }

                case 5: {
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    Account acc = findAccount(accounts, accNum);

                    if (acc == null) {
                        System.out.println("Account not found");
                    } else {
                        System.out.println(acc);
                    }
                    break;
                }

                default:
                    System.out.println("Invalid option!");
            }
        }

        sc.close();
    }
    private static Account findAccount(Account[] accounts, String accNum) {
        for (Account acc : accounts) {
            if (acc != null && acc.getAccountNumber().equals(accNum)) {
                return acc;
            }
        }
        return null;
}
}


