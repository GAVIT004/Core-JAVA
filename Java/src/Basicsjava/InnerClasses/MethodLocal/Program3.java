package Basicsjava.InnerClasses.MethodLocal;

public class Program3 {

    public void method1(){
        int x=10;
        final int y=20;

        class Inner{

            public void method2(){
                System.out.println(x);
                System.out.println(y);
            }
        }

        Inner inner=new Inner();
        inner.method2();
    }

    public static void main(String[] args) {
        Program3 program3=new Program3();
        program3.method1();
    }
}
