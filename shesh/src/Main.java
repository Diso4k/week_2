public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Dias";
        s1.age = 18;
        s1.gpa = 3.6;

        s1.printInfo();
        System.out.println(s1.isHonors());
    }
}