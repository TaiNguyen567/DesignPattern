package Behavioral.Observer.CA5;

public interface ATMListener {
    public boolean checkBalance(int amount);
    public void message(int amount, boolean b);
}
