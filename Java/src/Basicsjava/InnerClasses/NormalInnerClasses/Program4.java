package Basicsjava.InnerClasses.NormalInnerClasses;

public class Program4 {

    class Inner{

        public void method1(){
            System.out.println("Inner class method1");
        }
    }

    public static void main(String[] args) {

        Program4 program4=new Program4();
        Program4.Inner inner=program4.new Inner();
        inner.method1();

        Program4.Inner inner1=program4.new Inner();
        inner1.method1();
    }
}
