package atm;

import java.text.DecimalFormat;
import java.util.Scanner;

public class account {

    Scanner input = new Scanner(System.in);
    DecimalFormat moneyformat = new DecimalFormat("'$'###,##0.00");

    private int customerNumber;
    private int pinNumber;
    private double savingsBalance = 0;
    private double checkingBalance = 0;

    // Customer & PIN
    public int setcustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
        return customerNumber;
    }

    public int getCustomerNumber() {
        return customerNumber;
    }

    public int setPinNumber(int pinNumber) {
        this.pinNumber = pinNumber;
        return pinNumber;
    }

    public int getPinNumber() {
        return pinNumber;
    }

    // Balances
    public double getSavingbalance() {
        return savingsBalance;
    }

    public double getCheckingbalance() {
        return checkingBalance;
    }

    // Withdraw logic
    public void calcCheckingWithdraw(double amount) {
        checkingBalance -= amount;
    }

    public void calcsavingWithdraw(double amount) {
        savingsBalance -= amount;
    }

    // Deposit logic
    public void calcCheckingDeposit(double amount) {
        checkingBalance += amount;
    }

    public void calcSavingsdeposit(double amount) {
        savingsBalance += amount;
    }

    // Checking withdraw
    public void getCheckingWithdrawinput() {
        System.out.println("Checking Account Balance: " +
                moneyformat.format(checkingBalance));
        System.out.print("Amount to withdraw: ");

        double amount = input.nextDouble();

        if (amount > 0 && checkingBalance >= amount) {
            calcCheckingWithdraw(amount);
            System.out.println("New Checking Balance: " +
                    moneyformat.format(checkingBalance));
        } else {
            System.out.println("Insufficient funds.\n");
        }
    }

    // Savings withdraw
    public void getSavingWithdrawinput() {
        System.out.println("Savings Account Balance: " +
                moneyformat.format(savingsBalance));
        System.out.print("Amount to withdraw: ");

        double amount = input.nextDouble();

        if (amount > 0 && savingsBalance >= amount) {
            calcsavingWithdraw(amount);
            System.out.println("New Savings Balance: " +
                    moneyformat.format(savingsBalance));
        } else {
            System.out.println("Insufficient funds.\n");
        }
    }

    // Checking deposit
    public void getCheckingDepositInput() {
        System.out.print("Amount to deposit: ");
        double amount = input.nextDouble();

        if (amount > 0) {
            calcCheckingDeposit(amount);
            System.out.println("New Checking Balance: " +
                    moneyformat.format(checkingBalance));
        } else {
            System.out.println("Invalid amount.\n");
        }
    }

    // Savings deposit
    public void getSavingDepositinput() {
        System.out.print("Amount to deposit: ");
        double amount = input.nextDouble();

        if (amount > 0) {
            calcSavingsdeposit(amount);
            System.out.println("New Savings Balance: " +
                    moneyformat.format(savingsBalance));
        } else {
            System.out.println("Invalid amount.\n");
        }
    }
}
