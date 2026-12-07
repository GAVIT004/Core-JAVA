package Basicsjava.InnerClasses.MethodLocal;

public class Program2 {
    int x=10;
    static int y=20;

    public void method1(){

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
        Program2 program2=new Program2();
        program2.method1();
    }
}
