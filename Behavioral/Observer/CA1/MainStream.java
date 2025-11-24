package Behavioral.Observer.CA1;

import  java.util.List;


public class MainStream {
    public static void main(String[] args) {
        MyStream<List<MonHoc>> stream = new MyStream<>();
        DataAccess dataAccess = new DataAccess(stream);
        Client client1 = new Client(stream,"client1");
        Client client2 = new Client(stream,"client2");
        System.out.println("Lần 1");
        dataAccess.add(new MonHoc("01","Thể dục",1));
        System.out.println("Lần 2");
        dataAccess.add(new MonHoc("02", "Sinh học", 2));
    }
}
