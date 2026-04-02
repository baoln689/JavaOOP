package StaticJava;

public class BienStatic {
    public String email = "admin@example.com";
    public static String password = "123456";

    public static  void main(String[] args) {
        BienStatic object1 = new BienStatic();
        System.out.println(object1.email); //biến instance phải gọi thông qua đối tượng

        System.out.println(password); //biến static có thể gọi trực tiếp mà KHÔNG cần thông qua đối tượng
        System.out.println(BienStatic.password); //cũng có thể gọi thông qua tên lớp

        System.out.println(ConfigData.browser); //biến static của lớp khác cũng có thể gọi trực tiếp mà KHÔNG cần thông qua đối tượng
    }
}
