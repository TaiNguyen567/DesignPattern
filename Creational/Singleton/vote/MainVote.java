package Creational.Singleton.vote;

public class MainVote {
    public static void main(String[] args){
        User u1 = new User("Nghia");
        User u2 = new User("Dia");
        User u3 = new User("Khoi");
        u1.vote(Candidate.Trump);
        u2.vote(Candidate.Biden);
        u2.vote(Candidate.Trump);
//        Election.getInstance().printRes();
        u1.vote(Candidate.Biden);
        Election.getInstance().printRes();
    }
}
