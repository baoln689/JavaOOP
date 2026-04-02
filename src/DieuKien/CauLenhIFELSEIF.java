package DieuKien;

public class CauLenhIFELSEIF {
    public void checkRoleAndMenuDisplay(String role) {
        if (role.equals("Admin")) {
            System.out.println("Hiển thị 15 menu");
        }
        else if (role.equals("Customer")) {
            System.out.println("Hiển thị 5 menu");
        }
        else if (role.equals("Employee")) {
            System.out.println("Chuyển đến trang Home");
        }
        else {
            System.out.println("Chuyển đến trang Project Management");
        }
        //có thể thay thế thành 4 IF vẫn được
    }

    public static void main(String[] args) {
        float diemTrungBinh = 8.5f;

        if (diemTrungBinh >= 8) {
            System.out.println("Học sinh giỏi");}
        else if (diemTrungBinh < 8 && diemTrungBinh >= 6.5) {
            System.out.println("Học sinh khá");}
        else if (diemTrungBinh < 6.5 && diemTrungBinh >= 5) {
            System.out.println("Học sinh trung bình");}
        else if (diemTrungBinh < 5 && diemTrungBinh >= 2) {
            System.out.println("Học sinh yếu");}
        else {
            System.out.println("ở lại lớp");
        }
    }
}
