package MangMotChieu;

public class DemoMang {
    public static void main(String[] args) {
        //Khai báo Mảng/Array 1 chiều
        //Mảng kiểu số nguyên (int)
        int mangSoNguyen[] = new int[3]; //độ dài mảng là 3 phần tử

        //Thêm giá trị cho mảng
        mangSoNguyen[0] = 5;
        mangSoNguyen[1] = 10;
        mangSoNguyen[2] = 15;

        System.out.println("Vị trí thứ hai: " + mangSoNguyen[1]);
        //Duyệt mảng bằng vòng lặp FOR
        for (int i = 0; i < mangSoNguyen.length; i++) {
            System.out.println(mangSoNguyen[i]);
        }

        //Vừa khai báo mảng vừa khởi tạo giá trị cho mảng
        //Ko cần quan tâm độ dài mảng ban đầu
        int mang2[] = new int[]{5, 10, 15, 20, 25, 30, 35, 40};
        System.out.println("Vị trí thứ hai: " + mang2[1]);

        for(int i = 0; i<mang2.length; i++) {
            System.out.println(mang2[i]);
        }
    }
}
