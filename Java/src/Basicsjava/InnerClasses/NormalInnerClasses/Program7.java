package Basicsjava.InnerClasses.NormalInnerClasses;

public class Program7 {
    int x=10;
    static int y=20;

    class Inner{

        public void method1(){
            System.out.println(x);
            System.out.println(y);
        }
    }

    public static void main(String[] args) {

        new Program7().new Inner().method1();
    }
}
