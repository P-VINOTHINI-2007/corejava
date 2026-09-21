package oops;

public class copycons {

    String name;
    copycons(String name) {
        System.out.println("Object is created");
        this.name = name;
    }
    copycons(copycons obj) {
        this.name = obj.name;
    }

    public static void main(String[] args) {

        copycons s1 = new copycons("Vino");
        copycons s2 = new copycons(s1);

        System.out.println("s1 name: " + s1.name);
        System.out.println("s2 name: " + s2.name);
    }
}