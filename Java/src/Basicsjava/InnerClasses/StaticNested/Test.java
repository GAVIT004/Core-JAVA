package Basicsjava.InnerClasses.StaticNested;

public class Test {

    static class Nested{

        public static void main(String[] args) {

            System.out.println("Static Nested class main method");
        }
    }

    public static void main(String[] args) {

        System.out.println("Outer class main method");
    }
}
