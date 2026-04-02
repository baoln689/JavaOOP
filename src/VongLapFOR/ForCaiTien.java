package VongLapFOR;

public class ForCaiTien {
    public static void main(String[] args) {
        int array1[] = new int[]{5, 10, 15, 20, 25, 30};
        //Khai báo FOR cải tiến để duyệt qua tất cả phần tử của Mảng/ArrayList
        for (int tenbien1 : array1) {   //ko cần khai báo biến đếm và điều kiện dừng
            System.out.println(tenbien1);
        }
        //FOR cải tiến chỉ dùng để duyệt Mảng/ArrayList, ko dùng để lặp lại 1 đoạn code nào đó nhiều lần như FOR cơ bản
    }
}
