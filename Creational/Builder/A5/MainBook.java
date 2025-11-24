package Creational.Builder.A5;

public class MainBook {
    public static void main(String[] args){
        Book book = new Book.Builder()
                .buildTD("Tôi thấy hoa vàng trên cỏ xanh")
                .buildST(200)
                .buildTG("Nguyễn Nhật Ánh")
                .buildChuong("Chuong 1")
                .build();
        System.out.println(book.toString());

    }
}
