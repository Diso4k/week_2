public class Student {
    String name;
    int age;
    double gpa;

    void printInfo() {
        System.out.println(name + ", age " + age + ", GPA: " + gpa);
    }

    boolean isHonors() {
        return gpa >= 3.5;
    }
}