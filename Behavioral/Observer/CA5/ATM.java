package Behavioral.Observer.CA5;

public class ATM {
    ATMListener account;
    public void receiveCard(ATMListener account){
        this.account = account;
        System.out.println("ATM nhận thẻ");
    }
    public void returnCard(){
        if(account != null){
            System.out.println("ATM trả thẻ");
            account = null;
        }
    }
    public void withDraw(int amount){
        if(account == null)
            System.out.println("Chưa có thẻ!");
        else{
            if(account.checkBalance(amount)){
                System.out.println("Mời nhận tiền: "+amount);
                account.message(amount,true);
            }
            else {
                System.out.println("Số dư không khả dụng!");
                account.message(amount,false);
            }
        }


    }
}
