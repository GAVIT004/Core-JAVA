package Basicsjava.InnerClasses.StaticNested;

public class Test1 {

    int x=10;
    static int y=20;

    static class Nested{

        public void method(){
            //System.out.println(x);Non-static field 'x' cannot be referenced from a static context
            System.out.println(y);
        }
    }
}
