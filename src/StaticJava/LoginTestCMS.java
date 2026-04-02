package StaticJava;

public class LoginTestCMS {
    public void test01_LoginSuccess(){
        System.out.println(ConfigData.browser);
        System.out.println(ConfigData.windowSize);

        System.out.println("Test success");

    }

    public void test02_LoginFailedWithEmailInvalid(){
        System.out.println(ConfigData.browser);
        System.out.println(ConfigData.windowSize);

        System.out.println("Test failed");
    }
}
