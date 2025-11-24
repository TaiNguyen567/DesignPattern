package Creational.Singleton.vote;

import java.util.ArrayList;
import java.util.List;

import static Creational.Singleton.vote.Candidate.Trump;

public class Election {
    private static Election instance;
    int trump = 0;
    int biden = 0;
    List<String> votedUsers = new ArrayList<String>();

    private Election() {}

    public static Election getInstance() {
        if(instance == null)
            instance = new Election();
        return instance;
    }

    public void vote (Candidate c, String id) {
        for (var u : votedUsers){
            if (u.equals(id))
                return;
        }
        if (c == Trump)
            trump++;
        else
            biden++;
        votedUsers.add(id);
    }

    public void printRes() {
        System.out.println("Số lượt vote của ông Trump là: "+trump);
        System.out.println("Số lượt vote của ông Biden là: "+biden);
    }
}
