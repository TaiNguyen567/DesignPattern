package Creational.Singleton.lamlaivote;

import java.util.ArrayList;
import java.util.List;

import static Creational.Singleton.lamlaivote.Candidate2.Trump;


public class Election2 {
    private static Election2 instance;

    int trump = 0, biden = 0;

    private Election2() {}

    List<String> votedUser = new ArrayList<String>();

    public static Election2 getInstance() {
        if (instance == null)
            instance = new Election2();
        return instance;
    }

    void vote(Candidate2 c2, String id2){
        for (var u : votedUser) {
            if (u.equals(id2)) {
                return;
            }
        }
        if(c2 == Trump) {
            trump++;
        }
        else {
            biden++;
        }
        votedUser.add(id2);
    }

    public void printVotedUser(){
        System.out.println("Số lượt vote của Trump là: " +trump);
        System.out.println("Số lượt vote của Biden là: " +biden);
    }
}
