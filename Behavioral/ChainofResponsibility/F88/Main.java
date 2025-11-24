package Behavioral.ChainofResponsibility.F88;

public class Main {
    public static void main(String[] args) {
        // 1. Tạo các đối tượng nhân viên (các mắt xích trong chuỗi)
        // Bắt đầu từ cấp cao nhất (cuối chuỗi)
        NhanVienF88 chuTich = new Chutich("Chu Tich", "Nguyen Van An", 1000000);

        // Cấp trung gian, chỉ định cấp trên là 'chuTich'
        NhanVienF88 giamDoc = new NhanvienchovayF88("Giam Doc", "Tran Thi Binh", 500000, chuTich);

        // Cấp trung gian, chỉ định cấp trên là 'giamDoc'
        NhanVienF88 truongPhong = new NhanvienchovayF88("Truong Phong", "Le Van Canh", 200000, giamDoc);

        // Cấp thấp nhất (đầu chuỗi), chỉ định cấp trên là 'truongPhong'
        NhanVienF88 nhanVien = new NhanvienchovayF88("Nhan Vien", "Pham Thi Dung", 50000, truongPhong);

        // 2. Gửi yêu cầu vay tiền
        // Các yêu cầu sẽ bắt đầu từ 'nhanVien' (cấp thấp nhất)

        System.out.println("Khach hang A vay 30,000:");
        nhanVien.duyetChovay(30000); // Nhan Vien duyệt

        System.out.println("\nKhach hang B vay 150,000:");
        nhanVien.duyetChovay(150000); // Chuyển lên Truong Phong duyệt

        System.out.println("\nKhach hang C vay 350,000:");
        nhanVien.duyetChovay(350000); // Chuyển lên Giam Doc duyệt

        System.out.println("\nKhach hang D vay 800,000:");
        nhanVien.duyetChovay(800000); // Chuyển lên Chu Tich duyệt

        System.out.println("\nKhach hang E vay 1,500,000:");
        nhanVien.duyetChovay(1500000); // Chu Tich từ chối (Ra ngan hang vay)
    }
}
