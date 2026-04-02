package PhuongThuc;

public class HamCoThamSo {
    public int TinhTong(int number1, int number2) { //tham số dùng để nhận giá trị đầu vào khi gọi hàm
        return number1 + number2;
    }

    public void loginTest (String name, String password) {
        System.out.println("Navigate to URL...");
        System.out.println("Enter name: " + name);
        System.out.println("Enter password: " + password);
        System.out.println("Click login button...");
        System.out.println("Verify login successfully...");
    }

    public static void main(String[] args) {
            HamCoThamSo object1 = new HamCoThamSo();
            System.out.println(object1.TinhTong(25, 10));
            object1.loginTest("ngbao", "12345");
        }
}
