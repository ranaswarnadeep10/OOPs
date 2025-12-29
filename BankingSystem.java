import java.util.*;

// Account Interface
interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void calculateInterest();
    void viewBalance();
}

// SavingsAccount Class
class SavingsAccount implements Account {
    private double balance;
    double interestRate = 0.05; // 5% interest
    String accountHolder;

    public SavingsAccount(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited ₹" + amount + " in " + accountHolder + "'s Savings Account");
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn ₹" + amount + " from " + accountHolder + "'s Savings Account");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void calculateInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest ₹" + interest + " added to Savings Account of " + accountHolder);
    }

    public void viewBalance() {
        System.out.println(accountHolder + "'s Savings Account Balance: ₹" + balance);
    }
}

// CurrentAccount Class
class CurrentAccount implements Account {
    private double balance;
    private double overdraftLimit = 5000;
    private String accountHolder;

    public CurrentAccount(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited ₹" + amount + " in " + accountHolder + "'s Current Account");
    }

    public void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Withdrawn ₹" + amount + " from " + accountHolder + "'s Current Account");
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }

    public void calculateInterest() {
        System.out.println("Current Account does not earn interest.");
    }

    public void viewBalance() {
        System.out.println(accountHolder + "'s Current Account Balance: ₹" + balance);
    }
}

// Bank Class
class Bank {
    private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
        System.out.println("✅ Account added successfully!");
    }

    // Get account by index safely
    public Account getAccount(int index) {
        if (index >= 0 && index < accounts.size()) {
            return accounts.get(index);
        } else {
            return null;
        }
    }

    // Get total accounts count
    public int getTotalAccounts() {
        return accounts.size();
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the bank yet!");
        } else {
            System.out.println("\n--- All Account Balances ---");
            for (int i = 0; i < accounts.size(); i++) {
                System.out.print("[" + i + "] ");
                accounts.get(i).viewBalance();
            }
        }
    }
}

// Main Class
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== BANKING SYSTEM MENU ===");
            System.out.println("1. Add Savings Account");
            System.out.println("2. Add Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Calculate Interest (Savings only)");
            System.out.println("6. Show All Account Balances");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter initial balance: ");
                    double sbal = sc.nextDouble();
                    bank.addAccount(new SavingsAccount(sname, sbal));
                    break;

                case 2:
                    System.out.print("Enter account holder name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter initial balance: ");
                    double cbal = sc.nextDouble();
                    bank.addAccount(new CurrentAccount(cname, cbal));
                    break;

                case 3:
                    System.out.print("Enter account index (starting from 0): ");
                    int di = sc.nextInt();
                    System.out.print("Enter amount to deposit: ");
                    double damt = sc.nextDouble();
                    Account depAcc = bank.getAccount(di);
                    if (depAcc != null)
                        depAcc.deposit(damt);
                    else
                        System.out.println("Invalid account index!");
                    break;

                case 4:
                    System.out.print("Enter account index (starting from 0): ");
                    int wi = sc.nextInt();
                    System.out.print("Enter amount to withdraw: ");
                    double wamt = sc.nextDouble();
                    Account wAcc = bank.getAccount(wi);
                    if (wAcc != null)
                        wAcc.withdraw(wamt);
                    else
                        System.out.println("Invalid account index!");
                    break;

                case 5:
                    System.out.print("Enter account index (starting from 0): ");
                    int ii = sc.nextInt();
                    Account iAcc = bank.getAccount(ii);
                    if (iAcc != null && iAcc instanceof SavingsAccount)
                        iAcc.calculateInterest();
                    else
                        System.out.println("Invalid index or not a savings account!");
                    break;

                case 6:
                    bank.showAllAccounts();
                    break;

                case 7:
                    exit = true;
                    System.out.println("Thank you for using the Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}