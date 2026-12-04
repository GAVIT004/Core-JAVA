package Basicsjava.MultiThrading.Enhancement;

class CustomerThread extends Thread{
    static Integer customerID=0;

    private static ThreadLocal threadLocal=new ThreadLocal(){


        protected Integer initialValve(){
            return customerID;
        }
    };

    CustomerThread(String name){
        super(name);
    }

    @Override
    public void run(){
        System.out.println(Thread.currentThread()
                .getName()+" executing with customer id: "
        +threadLocal.get());
    }
}

public class Program7 {

    public static void main(String[] args) {

        CustomerThread customerThread=new CustomerThread("Customer Thread");
        customerThread.start();
        CustomerThread customerThread1=new CustomerThread("Customer Thread1");
        customerThread1.start();

    }
}
