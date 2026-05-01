package com.lld.atm.state;
import com.lld.atm.ATM;
public class IdleState implements ATMState {
    private final ATM atm;
    public IdleState(ATM atm) { this.atm = atm; }
    @Override public void insertCard(String cardNumber) {
        System.out.println("Card inserted: " + cardNumber);
        atm.setCurrentCard(cardNumber);
        atm.setState(new CardInsertedState(atm));
    }
    @Override public void enterPin(String pin) { System.out.println("Please insert card first"); }
    @Override public void selectTransaction(String type) { System.out.println("Please insert card first"); }
    @Override public void performTransaction(double amount) { System.out.println("Please insert card first"); }
    @Override public void ejectCard() { System.out.println("No card inserted"); }
}
