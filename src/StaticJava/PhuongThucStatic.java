package StaticJava;

public class PhuongThucStatic {
    public static int timeout = 1000;
    public void clickElement(String element){
        System.out.println("Wait for timeout: " + timeout);
        System.out.println("Click on element" + element);
    }

    public void setText(String text, String element){
        System.out.println("Set text" + text + "on element" + element);
    }

}
