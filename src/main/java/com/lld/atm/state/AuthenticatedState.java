package com.lld.atm.state;
import com.lld.atm.ATM;
public class AuthenticatedState implements ATMState {
    private final ATM atm;
    private String selectedTransaction;
    public AuthenticatedState(ATM atm) { this.atm = atm; }
    @Override public void insertCard(String c) { System.out.println("Card already inserted"); }
    @Override public void enterPin(String p) { System.out.println("Already authenticated"); }
    @Override public void selectTransaction(String type) {
        this.selectedTransaction = type;
        System.out.println("Transaction selected: " + type);
    }
    @Override public void performTransaction(double amount) {
        if (selectedTransaction == null) { System.out.println("Select transaction type first"); return; }
        switch (selectedTransaction) {
            case "WITHDRAW" -> {
                if (atm.getCashInMachine() < amount) { System.out.println("ATM has insufficient cash"); return; }
                atm.getAccount().withdraw(amount);
                atm.dispenseCash(amount);
                System.out.printf("Dispensed Rs %.2f | New balance: Rs %.2f%n", amount, atm.getAccount().getBalance());
            }
            case "DEPOSIT" -> {
                atm.getAccount().deposit(amount);
                System.out.printf("Deposited Rs %.2f | New balance: Rs %.2f%n", amount, atm.getAccount().getBalance());
            }
            case "BALANCE" -> System.out.printf("Balance: Rs %.2f%n", atm.getAccount().getBalance());
        }
    }
    @Override public void ejectCard() {
        System.out.println("Card ejected. Thank you!");
        atm.setCurrentCard(null);
        atm.resetPinAttempts();
        atm.setState(new IdleState(atm));
    }
}
