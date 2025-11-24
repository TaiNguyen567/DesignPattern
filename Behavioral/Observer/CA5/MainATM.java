package Behavioral.Observer.CA5;

public class MainATM {
    public static void main(String[] args) {
        ATM atm = new ATM();
        Account account =new Account(1_500_000, "HT",atm);
        account.insertCard();
        atm.withDraw(500_000);
        atm.withDraw(1_500_000);
        account.receiveCard();
        atm.withDraw(200_000);
    }
}
