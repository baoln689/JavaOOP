package StaticJava;

public class KhoiStatic {
    static String browser ="";
    static String getBrowser(){
        return browser;
    }

    static {   //static block: khối lệnh được thực thi ngay khi class được load vào bộ nhớ, trước khi bất kỳ đối tượng nào của class được tạo ra.
        System.out.println("Browser Initialized");
        browser = System.getProperty("browser");
        getBrowser();
    }
}
