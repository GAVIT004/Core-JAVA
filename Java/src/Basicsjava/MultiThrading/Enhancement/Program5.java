package Basicsjava.MultiThrading.Enhancement;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class MyCallable implements Callable{
    int num;

    MyCallable(int num){
        this.num=num;
    }
    @Override
    public Object call() throws Exception{
        System.out.println(Thread.currentThread()
                .getName()
        +"is....represent to find sum of first"
        +num
        +" numbers");

        int sum=0;

        for (int i=1;i<=num;i++){
            sum=sum+1;
        }

        return sum;
    }
}

public class Program5 {

    public static void main(String[] args)throws Exception {

        MyCallable[] jobs={
                new MyCallable(10),
                new MyCallable(20),
                new MyCallable(30)
        };

        ExecutorService executorService= Executors.newFixedThreadPool(3);

        for (MyCallable job:jobs){
            Future future=executorService.submit(job);
            System.out.println(future.get());
        }

        executorService.shutdown();
    }
}
