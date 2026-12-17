class Account {

    private int account_no;
    private String name;
    private double amount;


    public Account(int account_no, String name, double amount) {
        this.account_no = account_no;
        this.name = name;
        this.amount = amount;
    }


    public void deposit(double depositAmount) {
        if (depositAmount > 0) {
            amount += depositAmount;
            System.out.println("Deposited: " + depositAmount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }


    public void withdraw(double withdrawAmount) {
        if (withdrawAmount > 0 && withdrawAmount <= amount) {
            amount -= withdrawAmount;
            System.out.println("Withdrawn: " + withdrawAmount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount!");
        }
    }


    public void checkBalance() {
        System.out.println("Account Balance: " + amount);
    }


    public void displayAccountDetails() {
        System.out.println("Account No: " + account_no);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + amount);
    }
}


public class Main {
    public static void main(String[] args) {
        // Creating an Account object
        Account acc1 = new Account(107, "Sunidhi", 7000);

        // Display account details
        acc1.displayAccountDetails();

        // Performing transactions
        acc1.deposit(3000);
        acc1.withdraw(2000);
        acc1.checkBalance();
    }
}

