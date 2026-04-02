package Variables;

public class DemoVariable2 {
    public String name = "Nguyên Bảo"; //đây là biến toàn cục (instance), khai báo bên ngoài hàm, có thể dùng ở mọi hàm trong class này
    public static int age = 26; //đây là biến toàn cục (static), khai báo bên ngoài hàm, có thể dùng ở mọi hàm trong class này
//biến static ko bị reset giá trị khi tạo đối tượng mới

//đây là cấu trúc 1 hàm
    public void getInfo1(){
        String address = "TPHCM"; //đây là biến cục bộ (local), khai báo bên trong hàm, chỉ dùng được trong hàm này
        System.out.println(address);
        System.out.println(name);
        System.out.println(age);
    }

    public void getInfo2(){
        String address = "Hà Nội";
        System.out.println(address);
        System.out.println(name);
    }

    public static void main(String[] args) {
        System.out.println(age);
        System.out.println(DemoVariable2.age); //cách gọi biến static từ bên ngoài hàm main

        //Phải thông qua đối tượng class thì mới gọi sử dụng được biến instance
        DemoVariable2 demo = new DemoVariable2(); //tạo đối tượng demo từ class DemoVariable2 để gọi biến instance và hàm không phải static
        demo.getInfo1();
        demo.getInfo2();

        //thử commit lên github
    }
}
