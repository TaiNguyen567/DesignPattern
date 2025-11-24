package Behavioral.Observer.CA5;

public class Account implements ATMListener{
    private int balance;
    private String name;
    ATM atm;

    public Account(int balance, String name, ATM atm) {
        this.balance = balance;
        this.name = name;
        this.atm = atm;
    }

    @Override
    public boolean checkBalance(int amount) {
        return balance - amount >= 50;
    }

    @Override
    public void message(int amount, boolean b) {
        if(b){
            balance -= amount;
            System.out.println("Bạn rút tiền thành công với số tiền "+amount+" đồng");
            System.out.println("Số dư còn lại: " + balance);
        }
        else {
            System.out.println("Bạn rút tiền không thành công");
        }
    }
    public void insertCard(){
        atm.receiveCard(this);
    }
    public void receiveCard(){
        atm.returnCard();
    }
}
