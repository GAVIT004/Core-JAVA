package Basicsjava.InnerClasses.StaticNested;

public class Outer {

    static class Nested{

        public void method1(){

            System.out.println("Static Nested class method");
        }
    }

    public static void main(String[] args) {

        Nested nested=new Nested();
        nested.method1();

        Outer.Nested nested1=new Outer.Nested();
        nested1.method1();
    }
}
