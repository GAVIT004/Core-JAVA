package Basicsjava.MultiThrading.Enhancement;

public class Program6 {

    public static void main(String[] args) {

        ThreadLocal threadLocal=new ThreadLocal(){

            public Object initialValue(){
                return "ABC";
            }
        };

        System.out.println(threadLocal.get());
        threadLocal.set("BMW");
        System.out.println(threadLocal.get());
        threadLocal.remove();
        System.out.println(threadLocal.get());
    }
}
