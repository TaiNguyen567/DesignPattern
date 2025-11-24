package Creational.Singleton.lamlaivote;

public class Mainvote2 {
    public static void main(String[] args) {
        User2 u1 = new User2("Tài");
        User2 u2 = new User2("Chíp");
        User2 u3 = new User2("Bùi");
        u1.vote(Candidate2.Biden);
        u2.vote(Candidate2.Biden);
        u3.vote(Candidate2.Trump);
        u1.vote(Candidate2.Trump);
        Election2.getInstance().printVotedUser();
    }
}
