package Termwork;


import java.util.ArrayList;
import java.util.Scanner;

class Bankk {
    private static int nextAccountNumber = 1001;
    private String name;
    private String address;
    private int accountNumber;
    private double balance;

    // Constructor to initialize the bank account
    public Bankk(String name, String address, double initialBalance) {
        this.name = name;
        this.address = address;
        this.accountNumber = nextAccountNumber++;
        this.balance = initialBalance;
    }

    // Method to display account information
    public void displayInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Balance: " + balance);
    }

    // Method to deposit amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Method to withdraw amount
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid or insufficient amount for withdrawal");
        }
    }

    // Method to change address
    public void changeAddress(String newAddress) {
        address = newAddress;
        System.out.println("Address updated to: " + newAddress);
    }

    // Getters for account number and name (for identifying accounts)
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Bankk> bankAccounts = new ArrayList<>();

        // Enter the number of depositors
        System.out.print("Enter the number of depositors: ");
        int numDepositors = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        // Enter information for each depositor
        for (int i = 0; i < numDepositors; i++) {
            System.out.print("Enter name of depositor: ");
            String name = scanner.nextLine();
            System.out.print("Enter address of depositor: ");
            String address = scanner.nextLine();
            System.out.print("Enter initial balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine();  // Consume newline

            Bankk account = new Bankk(name, address, balance);
            bankAccounts.add(account);
            System.out.println("Account created with account number: " + account.getAccountNumber());
        }

        // Perform operations
        boolean continueOperations = true;
        while (continueOperations) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Display information of a depositor");
            System.out.println("2. Deposit amount");
            System.out.println("3. Withdraw amount");
            System.out.println("4. Change address");
            System.out.println("5. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    int accNumberToDisplay = scanner.nextInt();
                    scanner.nextLine();  // Consume newline
                    for (Bankk account : bankAccounts) {
                        if (account.getAccountNumber() == accNumberToDisplay) {
                            account.displayInfo();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter account number: ");
                    int accNumberToDeposit = scanner.nextInt();
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    scanner.nextLine();  // Consume newline
                    for (Bankk account : bankAccounts) {
                        if (account.getAccountNumber() == accNumberToDeposit) {
                            account.deposit(depositAmount);
                            account.displayInfo();
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter account number: ");
                    int accNumberToWithdraw = scanner.nextInt();
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    scanner.nextLine();  // Consume newline
                    for (Bankk account : bankAccounts) {
                        if (account.getAccountNumber() == accNumberToWithdraw) {
                            account.withdraw(withdrawAmount);
                            account.displayInfo();
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    int accNumberToChangeAddress = scanner.nextInt();
                    scanner.nextLine();  // Consume newline
                    System.out.print("Enter new address: ");
                    String newAddress = scanner.nextLine();
                    for (Bankk account : bankAccounts) {
                        if (account.getAccountNumber() == accNumberToChangeAddress) {
                            account.changeAddress(newAddress);
                            account.displayInfo();
                        }
                    }
                    break;
                case 5:
                    continueOperations = false;
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
        scanner.close();
    }
}
