package Basicsjava.InnerClasses.NormalInnerClasses;

public class Program8 {
    int x=10;

    class Inner{
        int x=100;

        public void method1(){
            int x=1000;
            System.out.println(x);
            System.out.println(this.x);
            System.out.println(Inner.this.x);
            System.out.println(Program8.this.x);
        }
    }

    public static void main(String[] args) {

        new Program8().new Inner().method1();
    }
}
