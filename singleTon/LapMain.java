
public class LapMain {

    public static void main(String[] args) {

        Laptop laptop = Laptop.getSingelTonLaptop();
        Laptop laptop1 = Laptop.getSingelTonLaptop();
        System.out.println(laptop.hashCode());
        System.out.println(laptop1.hashCode());

    }
}
