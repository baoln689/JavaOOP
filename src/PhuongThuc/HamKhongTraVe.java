package PhuongThuc;

public class HamKhongTraVe {

    //Khai bào hàm KHÔNG trả về giá trị để dùng lại nhiều lần
    public void showInfo() {
        String name = "Nguyên Bảo";
        String address = "Quy Nhơn";
        System.out.println(name);
        System.out.println(address);
    }

    public void displayVersion(){
        String version = "Version 1.0.0";
        System.out.println(version);
    }

    public static void main(String[] args) {
       HamKhongTraVe object1 = new HamKhongTraVe(); //cú pháp khởi tạo đối tượng từ class để gọi hàm không phải static
               object1.showInfo();
               object1.displayVersion();
    }
}
