package Basicsjava.InnerClasses.NormalInnerClasses;

class A{

    class B{

        class C{

            public void method1(){
                System.out.println("Inner most method1()");
            }
        }
    }
}

public class Program9 {

    public static void main(String[] args) {

        A a=new A();
        A.B b=a.new B();
        A.B.C c=b.new C();
        c.method1();
    }
}
