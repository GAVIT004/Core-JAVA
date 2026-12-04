package Basicsjava.MultiThrading.Enhancement;

public class Program2 {

    public static void main(String[] args) {
        ThreadGroup threadGroup=new ThreadGroup("ThreadGroup");
        ThreadGroup threadGroup1=new ThreadGroup(threadGroup,"ThreadGroup1");
        ThreadGroup threadGroup2=new ThreadGroup(threadGroup,"ThreadGroup2");
        threadGroup.setMaxPriority(3);
        Thread thread=new Thread(threadGroup,"Thread");
        System.out.println(threadGroup1.getMaxPriority());
        System.out.println(threadGroup2.getMaxPriority());
        System.out.println(thread.getPriority());
    }
}
