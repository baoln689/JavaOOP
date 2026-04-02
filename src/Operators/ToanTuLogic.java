package Operators;

public class ToanTuLogic {
    public static void main(String[] args) {
       /* int a = 10;
        int b = 20;
        int c = 30;

        System.out.println();*/


        int age = 20;
        boolean hasID = true;
        String address = "TPHCM";

        if (age >= 18 && hasID && address.equals("Quy Nhơn")) {
            System.out.println("Được phép vào");
        }

        boolean isAdmin = false;
        boolean isManager = true;

        if (isAdmin || isManager) {
            System.out.println("Có quyền truy cập");
        }

        String alertMessage = "Category has been inserted successfully";
        String alertMessageActual = "Dùng automation để lấy";
        String categoryName = "Dùng automation để lấy";

        if (alertMessageActual.equals(alertMessage) && categoryName.equals("Category01")) {
            System.out.println("Thêm category thành công");
        }

        if (!(age > 20)) {
            System.out.println("Đi NVQS");
        }

        int number1, number2;
        number2 = number1 = 5;

        //int number1 = 5;
        //int number2 = 5;

        System.out.println(number1 + number2);
    }

    public class TestThuTu {
        public static void main(String[] args) {
            int a = 20;
            int b = 5;
            int c = 10;

            System.out.println("a + b * c   = " + (a + b * c));
            System.out.println("(a + b) * c = " + ((a + b) * c));
            System.out.println("a / b - c   = " + (a / b - c));
            System.out.println("a / (b - c) = " + (a / (b - c)));
        }
    }
}
