package Basicsjava.MultiThrading.Synchronizetion;

//Daemon Thread

class MyThread5 extends Thread{


}

public class Program8 {

    public static void main(String[] args) {

        System.out.println(Thread.currentThread().isDaemon());
       /* Thread.currentThread().setDaemon(true);
        Exception in thread "main" java.lang.IllegalThreadStateException
        at java.base/java.lang.Thread.setDaemon(Thread.java:1403)
        at Basicsjava.MultiThrading.Synchronizetion.Program8.main(Program8.java:15)*/
        MyThread5 myThread5=new MyThread5();
        System.out.println(myThread5.isDaemon());
        myThread5.setDaemon(true);
        System.out.println(myThread5.isDaemon());
    }
}
