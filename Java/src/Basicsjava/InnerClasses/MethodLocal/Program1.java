package Basicsjava.InnerClasses.MethodLocal;

public class Program1 {

    public void method1(){

        class Inner{

            public void sum(int x,int y){
                System.out.println("The sum: "+(x+y));
            }
        }

        Inner inner=new Inner();
        inner.sum(10,20);
        inner.sum(100,200);
    }

    public static void main(String[] args) {
        Program1 program1=new Program1();
        program1.method1();

        class Inner{
            public void sum(int x,int y){
                System.out.println("The sum: "+(x+y));
            }
        }

        Inner inner=new Inner();
        inner.sum(10,20);
    }
}
