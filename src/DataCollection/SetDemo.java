package DataCollection;

import java.util.*;

public class SetDemo {
    public static void main(String [] args) {
        // Lưu trữ giá trị KHÔNG trùng lặp
        // KHÔNG cho phép lưu theo thứ tự
        Set<String> setTabBrowser = new TreeSet<>(Collections.reverseOrder());
        setTabBrowser.add("LNB123");
        setTabBrowser.add("BL123");
        setTabBrowser.add("BL123");
        setTabBrowser.add("NB9987");

        for (String tab: setTabBrowser){
            System.out.println(tab);
        }

//        List<String> list = new ArrayList<>(setTabBrowser);
//        Collections.sort(list);
//
//        for (String tab: setTabBrowser){
//            System.out.println(tab);
//        }

        System.out.println("=========================");
        System.out.println("Kiểm tra giá trị trong Set: " + setTabBrowser.contains("BL123"));
        System.out.println(setTabBrowser.remove("NB9987"));
        for (String tab: setTabBrowser){
            System.out.println(tab);
        }

    }
}
