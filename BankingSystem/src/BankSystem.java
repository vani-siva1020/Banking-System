import java.util.*;

class BankAccount {
    String accountNumber;
    String name;
    String password;
    String aadhaarNumber;
    double balance;
    List<String> transactionHistory;

    BankAccount(String accNo, String name, String password, String aadhaar, double balance) {
        this.accountNumber = accNo;
        this.name = name;
        this.password = password;
        this.aadhaarNumber = aadhaar;

        if (balance < 500) {
            this.balance = 500;
            System.out.println("Minimum balance set to 500");
        } else {
            this.balance = balance;
        }

        transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + this.balance);
    }

    void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
        System.out.println(" Deposited Successfully!");
    }

    void withdraw(double amount) {
        if ((balance - amount) >= 500) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println(" Withdrawal Successful!");
        } else {
            System.out.println(" Maintain minimum balance 500");
        }
    }

    void checkBalance() {
        System.out.println(" Balance: " + balance);
    }

    void showTransactions() {
        System.out.println("\n Transaction History:");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }
}

public class BankSystem {

    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n=== BANK SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    static void createAccount() {

        System.out.print("Enter Account Number: ");
        String accNo = sc.next();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set Password: ");
        String password = sc.nextLine();

        System.out.print("Enter 12-digit Aadhaar Number: ");
        String aadhaar = sc.next();

        if (!aadhaar.matches("\\d{12}")) {
            System.out.println(" Invalid Aadhaar!");
            return;
        }

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        accounts.add(new BankAccount(accNo, name, password, aadhaar, balance));

        System.out.println(" Account Created!");
    }

    static void login() {

        System.out.print("Enter Account Number: ");
        String accNo = sc.next();

        BankAccount user = null;

        for (BankAccount acc : accounts) {
            if (acc.accountNumber.equals(accNo)) {
                user = acc;
                break;
            }
        }

        if (user == null) {
            System.out.println(" Account not found!");
            return;
        }

        System.out.print("Enter Aadhaar Number: ");
        String aadhaar = sc.next();

        if (!aadhaar.equals(user.aadhaarNumber)) {
            System.out.println(" Aadhaar verification failed!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Password: ");



        String pass = sc.nextLine();

        if (!user.password.equals(pass)) {
            System.out.println(" Wrong password!");
            return;
        }

        System.out.println(" Login Successful! Welcome " + user.name);

        int choice;
        do {
            System.out.println("\n=== ACCOUNT MENU ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Transfer Money");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    user.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    user.withdraw(sc.nextDouble());
                    break;

                case 3:
                    user.checkBalance();
                    break;

                case 4:
                    user.showTransactions();
                    break;

                case 5:
                    transferMoney(user);
                    break;

                case 6:
                    System.out.println("Logged out!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void transferMoney(BankAccount sender) {

        System.out.print("Enter Receiver Account Number: ");
        String receiverAccNo = sc.next();

        BankAccount receiver = null;
        for (BankAccount acc : accounts) {
            if (acc.accountNumber.equals(receiverAccNo)) {
                receiver = acc;
                break;
            }
        }

        if (receiver == null) {
            System.out.println(" Receiver account not found!");
            return;
        }

        System.out.print("Enter Amount to Transfer: ");
        double amount = sc.nextDouble();
        if ((sender.balance - amount) >= 500) {

            sender.balance -= amount;
            receiver.balance += amount;

            sender.transactionHistory.add("Transferred " + amount + " to Account: " + receiver.accountNumber);
            receiver.transactionHistory.add("Received " + amount + " from Account: " + sender.accountNumber);

            System.out.println(" Transfer Successful!");

        } else {
            System.out.println(" Transfer failed! Maintain minimum balance 500");
        }
    }
}