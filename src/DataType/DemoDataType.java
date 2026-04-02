package DataType;

public class DemoDataType {
    public static void main(String[] args)
    {
        String name = "Selenium Java";

        //Kiểu dữ liệu chỉ lưu SỐ NGUYÊN
        byte number1 = 127;
        short number2 = 32767;
        int number3 = 2147483647; // thường dùng trong automation test
        long number4 = 300000000L;

        //Kiểu dữ liệu chỉ lưu SỐ THẬP PHÂN
        float laiSuat = 5.2f;
        double soPi = 3.1415926535897; // thường dùng trong automation test

        //Kiểu dữ liệu ĐÚNG SAI
        boolean check = true;
        boolean result = false;

        //Kiểu ký tự
        char kyTu = 'a';
        char isDeleted = '1'; //dùng char để lưu trạng thái (flag) trong database


        System.out.println(number1);
    }

}
