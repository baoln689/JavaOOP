package SwitchCase;

public class CauLenhSwitchCase {
    public static void main(String[] args) {
        String browser = "Chrome";

        switch (browser) {
            case "Chrome":
                System.out.println("Khởi tạo trình duyệt Chrome");
                //WebDriver driver = new ChromeDriver();
                break;
            case "Edge":
                System.out.println("Khởi tạo trình duyệt Edge");
                break;
            case "Firefox":
                System.out.println("Khởi tạo trình duyệt Firefox");
                break;
            default:
                System.out.println("Khởi tạo trình duyệt mặc định");
                // Khối lệnh này được thực thi
                // nếu tất cả các điều kiện trên không thỏa mãn
        }
    }
}
