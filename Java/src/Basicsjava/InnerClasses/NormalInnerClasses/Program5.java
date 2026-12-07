package Basicsjava.InnerClasses.NormalInnerClasses;

public class Program5 {

    class Inner{

        public void method1(){
            System.out.println("Inner class method1() ");
        }
    }

    public void method2(){
        System.out.println("Outer class method2()");

        Inner inner=new Inner();
        inner.method1();
    }

    public static void main(String[] args) {

        Program5 program5=new Program5();
        program5.method2();
    }
}
