package Creational.Singleton.lamlaivote;

public class User2 {
    String id2;

    public User2(String id2) {
        this.id2 = id2;
    }
    public void vote(Candidate2 c2){
        Election2.getInstance().vote(c2,id2);
    }
}
