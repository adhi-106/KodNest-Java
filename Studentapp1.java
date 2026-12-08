class Student1 {
    String name;
    int age;
    double height;

    void study() {
        System.out.println("Studying");
    }

    void sleep() {
        System.out.println("Sleeping");
    }
}

public class Studentapp1 {
    public static void main(String[] args) {
        Student1 s1 = new Student1();

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.height);
    }

}
