package DieuKien;

public class CauLenhIF {
    public void createBrowser(String browser){
        String browserSystem = System.getProperty("browser");
        if (browserSystem != null) {
            browser = browserSystem;
        }
    }

    public static void main(String[] args) {
      String actualCustomerName = "Nga 012"; //từ automation lấy được
      int customerID = 123;

      if (actualCustomerName.equals("Nga 01") && customerID == 123 ){
          System.out.println("TC Add new customer passed");
        }
      if (customerID == 123){
          System.out.println("TC Add new customer passed");
      }
    }
}
