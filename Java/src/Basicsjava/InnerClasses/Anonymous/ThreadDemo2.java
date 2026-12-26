package Basicsjava.InnerClasses.Anonymous;

class MyRunnable implements Runnable{

    @Override
    public void run() {

        for (int i = 0; i < 10; i++) {
            System.out.println("Child Thread");
        }
    }
}

public class ThreadDemo2 {

    public static void main(String[] args) {

        MyRunnable myRunnable=new MyRunnable();
        Thread thread=new Thread(myRunnable);
        thread.start();

        for (int i = 0; i < 10; i++) {
            System.out.println("Main Thread");
        }
    }
}
