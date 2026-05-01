package com.lld.atm;
import com.lld.atm.model.BankAccount;
import com.lld.atm.state.*;
import java.util.HashMap;
import java.util.Map;
public class ATM {
    private ATMState state;
    private String currentCard;
    private int pinAttempts;
    private double cashInMachine;
    private final Map<String, BankAccount> bank = new HashMap<>();

    public ATM(double initialCash) {
        this.cashInMachine = initialCash;
        this.state = new IdleState(this);
    }

    public void addAccount(BankAccount account) { bank.put(account.getAccountNumber(), account); }

    public void insertCard(String cardNumber) { state.insertCard(cardNumber); }
    public void enterPin(String pin) { state.enterPin(pin); }
    public void selectTransaction(String type) { state.selectTransaction(type); }
    public void performTransaction(double amount) { state.performTransaction(amount); }
    public void ejectCard() { state.ejectCard(); }

    public boolean validatePin(String pin) {
        BankAccount acc = bank.get(currentCard);
        return acc != null && acc.validatePin(pin);
    }

    public BankAccount getAccount() { return bank.get(currentCard); }
    public void dispenseCash(double amount) { cashInMachine -= amount; }
    public double getCashInMachine() { return cashInMachine; }
    public void setState(ATMState state) { this.state = state; }
    public void setCurrentCard(String card) { this.currentCard = card; this.pinAttempts = 0; }
    public void incrementPinAttempts() { pinAttempts++; }
    public void resetPinAttempts() { pinAttempts = 0; }
    public int getPinAttempts() { return pinAttempts; }
}
