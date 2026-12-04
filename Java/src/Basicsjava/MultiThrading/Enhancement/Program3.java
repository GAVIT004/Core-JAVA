package Basicsjava.MultiThrading.Enhancement;

import java.util.concurrent.locks.ReentrantLock;

class Display{

    ReentrantLock reentrantLock=new ReentrantLock();

    public void wish(String name){
        reentrantLock.lock();

        for (int i=0;i<10;i++){
            System.out.println("Good Morning");

            try {
                Thread.sleep(2000);
            }catch (InterruptedException interruptedException){
                interruptedException.printStackTrace();
            }

            System.out.println(name);
        }
        reentrantLock.unlock();
    }
}

class MyThread extends Thread{

    Display display;
    String name;

    MyThread(Display display,String name){
        this.display=display;
        this.name=name;
    }

    @Override
    public void run(){
        display.wish(name);
    }
}

public class Program3 {

    public static void main(String[] args) {

        Display display=new Display();
        MyThread myThread=new MyThread(display,"Dhoni");
        MyThread myThread1=new MyThread(display,"YuiRaj");
        MyThread myThread2=new MyThread(display,"Kohili");
        myThread.start();
        myThread1.start();
        myThread2.start();
    }
}
