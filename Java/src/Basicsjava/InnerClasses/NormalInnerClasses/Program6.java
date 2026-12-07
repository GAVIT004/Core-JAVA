package Basicsjava.InnerClasses.NormalInnerClasses;

class Outer{

    class Inner{

        public void method1(){
            System.out.println("Inner class method1()");
        }
    }
}

public class Program6 {

    public static void main(String[] args) {

        Outer outer=new Outer();
        Outer.Inner inner=outer.new Inner();
        inner.method1();

    }
}

