package Basicsjava.MultiThrading.Synchronizetion;

class MyThread6 extends Thread{

    public void run(){

        for (int i=0;i<=5;i++){
            System.out.println("Child Thread");
        }

        try {
            Thread.sleep(2000);
        }catch (InterruptedException interruptedException){
            interruptedException.getMessage();
        }
    }
}

public class Program9 {

    public static void main(String[] args) {

        MyThread6 myThread6=new MyThread6();
        myThread6.setDaemon(true);
        myThread6.start();
        System.out.println("End of main thread");
    }
}
