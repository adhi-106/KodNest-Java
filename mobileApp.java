class mobile {
    String brand;
    String model;
    double price;
    int battery;
    boolean is5G;

    void makeCall() {
        System.out.println("Making a call");
    }

    void sendMessage() {
        System.out.println("Sending message");
    }

    void playMusic() {
        System.out.println("Playing music");

    }

    void chargeMobile() {
        System.out.println("Charging mobile");

    }

    void displayDetails() {
        System.out.println("Displating details");
    }

}

public class mobileapp {

    public static void main(String[] args) {
        mobile m1 = new mobile();

        m1.brand = "Samsung ";
        m1.model = "S21 ";
        m1.price = 35000;
        m1.battery = 4000;
        m1.is5G = true;
        mobile m1 = new mobile();

        m2.brand = "Sams ";
        m2.model = "S21 ";
        m2.price = 35000;
        m2.battery = 4000;
        m2.is5G = true;
        displaydetails(m1);
    }

}

void displaydetails(mobile m1) {
    System.out.println(m1.brand);
    System.out.println(m1.model);
    System.out.println(m1.price);
    System.out.println(m1.battery);
    System.out.println(m1.is5G);
}