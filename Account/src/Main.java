//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        class Account {

            private int account_no;
            private String name;
            private double amount;

            // Constructor
    public Account(int account_no, String name, double amount) {
                this.account_no = account_no;
                this.name = name;
                this.amount = amount;
            }

            // Method to deposit money
            public void deposit(double depositAmount) {
                if (depositAmount > 0) {
                    amount += depositAmount;
                    System.out.println("Deposited: " + depositAmount);
                } else {
                    System.out.println("Invalid deposit amount!");
                }
            }

            // Method to withdraw money
            public void withdraw(double withdrawAmount) {
                if (withdrawAmount > 0 && withdrawAmount <= amount) {
                    amount -= withdrawAmount;
                    System.out.println("Withdrawn: " + withdrawAmount);
                } else {
                    System.out.println("Insufficient Balance or Invalid Amount!");
                }
            }

            // Method to check balance
            public void checkBalance() {
                System.out.println("Account Balance: " + amount);
            }

            // Method to display account details
            public void displayAccountDetails() {
                System.out.println("Account No: " + account_no);
                System.out.println("Name: " + name);
                System.out.println("Balance: " + amount);
            }
        }
        public static void main



