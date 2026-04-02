package XuLyChuoi;

public class EmptyBlank {
    public static void main(String[] args) {
        String chuoi1 = "";
        String chuoi2 = "   ";

        if (chuoi2.isEmpty() == true) {
            System.out.println("Rỗng");
        } else {
            System.out.println("Không rỗng");
        }

        if (chuoi2.isBlank() == true) {
            System.out.println("Rỗng");
            System.out.println("TC failed, vì ko chứa text nào cả");
        } else {
            System.out.println("Không rỗng");
            System.out.println("TC passed, vì có chứa text nào đó");
        }
    }
    // isBlank() = true: khi chuỗi ko chứa text nào cả, hoặc chỉ chứa khoảng trắng
    // Nếu field ko bắt buộc phải nhập (chấp nhận khoảng trắng): isEmpty()
    // Nếu field BẮT BUỘC phải nhập (ko chấp nhận khoảng trắng): isBlank()
}
