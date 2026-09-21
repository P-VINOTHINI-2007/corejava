package oops;
public class Study {

    String name;
    int age;
    String dept;

    void studying() {
        System.out.println(name + " is studying");
        System.out.println("Age: " + age);
        System.out.println("Department: " + dept);
    }

    void exam() {
        System.out.println(name + " is writing exam");
        System.out.println("Age: " + age);
        System.out.println("Department: " + dept);
    }

    public static void main(String[] args) {

        Study s1 = new Study();
        s1.name = "vino";
        s1.age=21; 
        s1.dept = "IT ";

        Study s2 = new Study();
        s2.name = "abi";
        s2.age = 20;
        s2.dept = "CSE";

        s1.studying();

        System.out.println();

        s2.exam();
       

    }
}