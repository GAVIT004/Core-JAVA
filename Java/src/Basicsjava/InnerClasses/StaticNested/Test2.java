package Basicsjava.InnerClasses.StaticNested;

interface Outer1{

    void method1();

    interface Inner{

         void method2();
    }
}

class Test3 implements Outer1{

    @Override
    public void method1() {

        System.out.println("Outer interface method1()");
    }
}

class Test4 implements Outer1.Inner{

    @Override
    public void method2() {
        System.out.println("Inner interface method2()");
    }
}

public class Test2 {

    public static void main(String[] args) {

        Test3 test3=new Test3();
        test3.method1();

        Test4 test2=new Test4();
        test2.method2();
    }
}
