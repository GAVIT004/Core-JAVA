package Basicsjava.MultiThrading.Enhancement;

class ParentThread extends Thread{

    public static InheritableThreadLocal inheritableThreadLocal=new InheritableThreadLocal(){

        public Object childValue(Object parent){
            return "CC";
        }
    };

    @Override
    public void run(){
        inheritableThreadLocal.set("PP");
        System.out.println("Parent thread value....." +inheritableThreadLocal.get());
        ChildThread childThread=new ChildThread();
        childThread.start();
    }
}

class ChildThread extends Thread{

    public void run(){
        System.out.println("Child thread value....."+ParentThread.inheritableThreadLocal.get());
    }
}

public class Program8 {

    public static void main(String[] args) {

        ParentThread parentThread=new ParentThread();
        parentThread.start();
    }
}
