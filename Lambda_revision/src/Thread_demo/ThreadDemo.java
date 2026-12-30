package Thread_demo;

public class ThreadDemo {
    public static void main(String[] args){
        //First Thread: Thread - John
        Runnable thread1 = ()->{
            // This is Body of thread
            for(int i=0;i<10;i++){
                System.out.println(i+" ");
                try{
                    Thread.sleep(1000);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        };

        Runnable thread2 = ()->{
                try{
                    for(int i=1; i<=10;i++) {
                        System.out.println(2 * i + " ");
                        Thread.sleep(1000);
                    }
                }catch(InterruptedException e) {
                    e.printStackTrace();
                }
        };

//
//        Thread t = new  Thread(thread1);
//        t.setName("John");
//        t.start();


        Thread t2 = new Thread(thread2);
        t2.setName("Demo");
        t2.start();

    }
}
