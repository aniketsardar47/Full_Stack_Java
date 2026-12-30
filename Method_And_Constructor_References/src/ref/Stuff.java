package ref;

public class Stuff {
    public static void doStuff(){
        System.out.println("This is a Stuff");
        System.out.println("I am doing stuff");
    }

    public static void ThreadTask(){
        for(int i=1;i<=10;i++){
            System.out.print(2*i+" ");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
