public class Laptop {

    String brand = "Lenovo";  

    void showBrand1() {
        System.out.println("Brand (method 1): " + brand);
    }

    void showBrand2() {
        System.out.println("Brand (method 2): " + brand);
    }

    public static void main(String[] args) {
        Laptop d = new Laptop();   

        d.showBrand1();  
        d.showBrand2();  
    }
}