package DataCollection;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        // Dạng key - value

        //Khai báo Map
        Map<String, String> map = new HashMap<>();
        // Thêm dữ liệu
        map.put("browser", "chrome");
        map.put("os", "windows");
        map.put("headless", "true");
        map.put("browser", "edge");
        map.put("screenshot", "true");

        //In dữ liệu từ Map
        //Truy xuất giá tri theo key
        System.out.println(map.get("os"));

        //Get hết giá trị key - value
        for(Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        map.remove("headless");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


    }


}
