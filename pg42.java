
class Studentapp {

    public static void main(String[] args) {

        pg42 s1 = new pg42();
        s1.roll = 1;
        s1.name = "Adithya";
        System.out.println(s1.roll);
        System.out.println(s1.name);
        s1.run();
    }
}

public class pg42 {
    int roll;
    String name;

    void run() {
        System.out.println("Running");
    }
}
