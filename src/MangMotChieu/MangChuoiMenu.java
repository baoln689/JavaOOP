package MangMotChieu;

public class MangChuoiMenu {
    public static void main (String[] args){
        String menuList[] = new String[]{"Dashboard", "Customers", "Projects", "Tasks"};

        for (String menu : menuList) {
            System.out.println(menu);

            if (menu.equals("Projects")) {
                System.out.println("Có chứa menu Projects");
                break;
            } else {
                System.out.println("Ko chứa menu Projects");
            }
        }

        System.out.println("=========================");

        boolean checkMenu = false;

        for (String menu: menuList){
            System.out.println(menu);

            if (menu.equals("Customer123")) {
                checkMenu = true;
                break;
            }
        }
        if (checkMenu == true) {
            System.out.println("Có chứa menu Customer123");
        } else {
            System.out.println("Không tồn tại menu Customer123");
        }
    }
}
