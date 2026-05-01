package com.lld.atm.state;
public interface ATMState {
    void insertCard(String cardNumber);
    void enterPin(String pin);
    void selectTransaction(String type);
    void performTransaction(double amount);
    void ejectCard();
}