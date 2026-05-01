package com.lld.atm.model;
import com.lld.atm.enums.TransactionType;
import java.util.ArrayList;
import java.util.List;
public class BankAccount {
    private final String accountNumber;
    private final String pin;
    private double balance;
    private final List<String> transactionHistory = new ArrayList<>();
    public BankAccount(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber; this.pin = pin; this.balance = balance;
    }
    public boolean validatePin(String inputPin) { return this.pin.equals(inputPin); }
    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("DEPOSIT +" + amount + " | Balance: " + balance);
    }
    public void withdraw(double amount) {
        if (amount > balance) throw new IllegalStateException("Insufficient funds");
        balance -= amount;
        transactionHistory.add("WITHDRAWAL -" + amount + " | Balance: " + balance);
    }
    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
    public List<String> getTransactionHistory() { return transactionHistory; }
}