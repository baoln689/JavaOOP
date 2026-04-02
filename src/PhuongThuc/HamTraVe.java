package PhuongThuc;

//Khai bào hàm TRẢ VỀ giá trị để dùng lại nhiều lần
public class HamTraVe {
    public String getVersion(){
        String version = "1.0.0";
        return version;
    }

    public int getCategoryTotal(){
        int categoryTotal = 5;
        return categoryTotal;
    }

    public static void main(String[] args) {
        HamTraVe object1 = new HamTraVe();
        String ver = object1.getVersion();
        System.out.println(ver);

//        HamKhongTraVe object2 = new HamKhongTraVe();
//        object2.showInfo();
//        object2.displayVersion();
    }
}
