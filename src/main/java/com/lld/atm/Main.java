package com.lld.atm;
import com.lld.atm.model.BankAccount;
public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM(50000.0);
        atm.addAccount(new BankAccount("ACC001", "1234", 10000.0));
        atm.addAccount(new BankAccount("ACC002", "5678", 5000.0));

        System.out.println("=== Session 1: Successful withdrawal ===");
        atm.insertCard("ACC001");
        atm.enterPin("wrong");
        atm.enterPin("1234");
        atm.selectTransaction("WITHDRAW");
        atm.performTransaction(2000.0);
        atm.selectTransaction("BALANCE");
        atm.performTransaction(0);
        atm.ejectCard();

        System.out.println("\n=== Session 2: Deposit ===");
        atm.insertCard("ACC002");
        atm.enterPin("5678");
        atm.selectTransaction("DEPOSIT");
        atm.performTransaction(1000.0);
        atm.ejectCard();

        System.out.println("\n=== Session 3: Wrong PIN x3 (card block) ===");
        atm.insertCard("ACC001");
        atm.enterPin("0000");
        atm.enterPin("0000");
        atm.enterPin("0000");
    }
}
