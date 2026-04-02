package DataCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo {
    public static void main(String [] args) {
        //Khai báo List dạng 1 -
        List<String> listMenu = new ArrayList<>();

        //Khai báo List dạng 2
        ArrayList<String> listMenu1 = new ArrayList<>();

        //Thêm phần tử vào List
        listMenu.add("Dashboard");
        listMenu.add("Customer");
        listMenu.add("Project");
        listMenu.add("Task");
        listMenu.add("Contract");
        listMenu.add("Dashboard");
        listMenu.add("Project");


        //Get phần tử theo vị trí chỉ định
        System.out.println(listMenu.get(3));

        //Duyệt hết List
        for (String menu : listMenu) {
            System.out.println(menu);
        }

        System.out.println("=========================");

        listMenu.add("Report");
        for (String menu : listMenu) {
            System.out.println(menu);
        }

        //Thêm phần tử theo vị trí chỉ định
        listMenu.add(7, "Support");
        for (String menu : listMenu) {
            System.out.println(menu);
        }
//        System.out.println("=========================");
//        //Xóa phần tử khỏi List
//        listMenu.remove("Dashboard");
//        for (String menu : listMenu) {
//            System.out.println(menu);
//        }

        System.out.println("=========================");
        //Kiểm tra giá trị trong List
        System.out.println("Kiểm tra menu: " + listMenu.contains("Project"));

        System.out.println("**************************");
        //So sánh 2 list
        List<String> listMenu2 = new ArrayList<>();

        //Thêm phần tử vào List
        listMenu2.add("Dashboard");
        listMenu2.add("Customer");
        listMenu2.add("Project");
        listMenu2.add("Task");
        listMenu2.add("Contract");
        listMenu2.add("Dashboard");
        listMenu2.add("Project");
        for (String menu2 : listMenu2) {
            System.out.println(menu2);
        }

        System.out.println("So sánh 2 list: " + listMenu.equals(listMenu2));

        // Sắp xếp tăng dần các phần tử
        Collections.sort(listMenu);
        for (String menu: listMenu){
            System.out.println(menu);
        }
    }
}

