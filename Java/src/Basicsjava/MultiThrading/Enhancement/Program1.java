package Basicsjava.MultiThrading.Enhancement;

public class Program1 {

    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getThreadGroup().getName());
        System.out.println(Thread.currentThread().getThreadGroup().getParent().getName());

        ThreadGroup threadGroup=new ThreadGroup("First thread group");
        System.out.println(threadGroup.getName());

        ThreadGroup threadGroup1=new ThreadGroup(threadGroup,"Second thread group");
        System.out.println(threadGroup1.getParent().getName());
        System.out.println(threadGroup1.getName());

        System.out.println(threadGroup1.getMaxPriority());
        threadGroup1.setMaxPriority(Thread.MIN_PRIORITY);
        threadGroup1.list();
        System.out.println(threadGroup1.activeCount());
        System.out.println(threadGroup1.activeGroupCount());
        //System.out.println(threadGroup1.isDaemon());'isDaemon()' is deprecated since version 16 and marked for removal
        threadGroup1.interrupt();
       // threadGroup1.destroy();'destroy()' is deprecated since version 16 and marked for removal
    }
}
