package Creational.Singleton.access;

import java.util.*;

public class DataAccessUpgrade {
    private static Dictionary<String, DataAccessUpgrade> instance = new Hashtable<>();

    List<SanPham> sps = new ArrayList<>();

    public static DataAccessUpgrade getInstance(String tag){
        if(instance.get(tag) == null){
            instance.put(tag,new DataAccessUpgrade());
        }
        return instance.get(tag);
    }

    public void them(SanPham s){
        sps.add(s);
    }

    public void display(){
        for (var sp : sps){
            System.out.println(sp.toString());
        }
    }
}
