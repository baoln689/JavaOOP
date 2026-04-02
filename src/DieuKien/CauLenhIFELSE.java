package DieuKien;

public class CauLenhIFELSE {
    public static void main(String[] args) {
        String actualCustomerName = "Nga 012"; //từ automation lấy được
        int customerID = 123;

        if (actualCustomerName.equals("Nga 01") && customerID == 123 ){
            System.out.println("TC Add new customer passed");
        }
        else {
            System.out.println("TC Add new customer failed");
        }

    }
}
