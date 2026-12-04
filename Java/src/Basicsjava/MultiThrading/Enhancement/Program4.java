package Basicsjava.MultiThrading.Enhancement;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class PrintJob implements Runnable{

    String name;

    PrintJob(String name){
        this.name=name;
    }

    @Override
    public void run(){
        System.out.println(name
                +"...Job started by thread: "
                +Thread.currentThread()
                .getName());

        try {
            Thread.sleep(5000);
        }catch (InterruptedException interruptedException){
            interruptedException.getMessage();
        }

        System.out.println(name
        +"...Job finished by thread: "
        +Thread.currentThread()
                .getName());
    }
}

public class Program4 {

    public static void main(String[] args) {

        PrintJob[] jobs={
                new PrintJob("Aditya"),
                new PrintJob("Ashutosh"),
                new PrintJob("Ashish"),
                new PrintJob("Laxman")
        };

        ExecutorService executorService= Executors.newFixedThreadPool(3);

        for (PrintJob job:jobs){
            executorService.submit(job);
        }

        executorService.shutdown();
    }
}
