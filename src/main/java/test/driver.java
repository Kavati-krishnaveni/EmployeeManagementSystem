package test;

public class driver {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("DRIVER FOUND ✅");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}