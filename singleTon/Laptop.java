
public class Laptop {

    private static Laptop laptop;
    
    private Laptop(){
    }

    public static Laptop getSingelTonLaptop() {
        if (laptop == null) {
            synchronized (Laptop.class) {
                if (laptop == null) {
                    laptop = new Laptop();
                }
            }

        }
        return laptop;
    }
}
