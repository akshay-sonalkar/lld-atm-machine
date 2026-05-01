package com.lld.atm.state;
import com.lld.atm.ATM;
public class CardInsertedState implements ATMState {
    private final ATM atm;
    public CardInsertedState(ATM atm) { this.atm = atm; }
    @Override public void insertCard(String c) { System.out.println("Card already inserted"); }
    @Override public void enterPin(String pin) {
        if (atm.validatePin(pin)) {
            System.out.println("PIN verified");
            atm.setState(new AuthenticatedState(atm));
        } else {
            System.out.println("Wrong PIN");
            atm.incrementPinAttempts();
            if (atm.getPinAttempts() >= 3) {
                System.out.println("Card blocked after 3 failed attempts");
                atm.setState(new IdleState(atm));
                atm.setCurrentCard(null);
            }
        }
    }
    @Override public void selectTransaction(String t) { System.out.println("Enter PIN first"); }
    @Override public void performTransaction(double a) { System.out.println("Enter PIN first"); }
    @Override public void ejectCard() {
        System.out.println("Card ejected");
        atm.setCurrentCard(null);
        atm.setState(new IdleState(atm));
    }
}
