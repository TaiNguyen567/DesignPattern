package Creational.Singleton.access;

import java.util.ArrayList;
import java.util.List;

public class DataAccess {
    private static DataAccess instance;
    List<SanPham> sps = new ArrayList<>();
//    Khi nao hinh thoi rooxng thi khai bao them

    public DataAccess(){

    }

    public static DataAccess getInstance() {
        if (instance == null)
            instance = new DataAccess();
        return instance;
    }
        public void add(SanPham s){
            sps.add(s);
        }
        public void display(){
        for(var s: sps)
            System.out.println(s.toString());
        }

}

