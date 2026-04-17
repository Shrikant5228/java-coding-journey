public class MultiThreading extends Thread {
    @Override
    public void run(){
        String name=Thread.currentThread().getName();
       int priority= Thread.currentThread().getPriority();
        for (int i = 0; i <10 ; i++) {
            System.out.println("Name :"+name+" Priority:"+priority+" run() executed :" + i);
        }
    }


    public static void main(String[] args) {
        MultiThreading obj=new MultiThreading();
       Thread t1=new Thread(obj);
       Thread t2=new Thread(obj);
       t1.setName("First-Name");
        t2.setName("Second-Name");
       t1.setPriority(10);
       t2.setPriority(1);
       t1.start();
       t2.start();

    }
}
