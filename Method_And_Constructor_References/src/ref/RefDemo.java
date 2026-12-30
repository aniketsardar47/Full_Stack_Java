package ref;

public class RefDemo {
    public static void main(String[] args) {
        System.out.println("Learning Method references");

        //Giving Reference of Stuff.doStuff() to WorkInter Interface
        // Referred to Static Method
        // ClassName::methodName
        WorkInter work = Stuff::doStuff;
        work.doTask();

        // Using - Thread Runnable Interface
        Runnable runnable = Stuff::ThreadTask;

        Thread thread = new Thread(runnable);
        thread.start();


        //For referring Non-Static method
        //Object::methodName
     }
}
