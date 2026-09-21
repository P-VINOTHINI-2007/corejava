package oops;

public class para {

    String name;
    para() {
        // System.out.println("Default constructor");
        
    }

    para(String name) {
        System.out.println("object is created");
        this.name = name;
    }

    public static void main(String[] args) {
        para s = new para();
        para s1 = new para("Vinothini");

        System.out.println(s.name);
        System.out.println(s1.name);
    }
}
