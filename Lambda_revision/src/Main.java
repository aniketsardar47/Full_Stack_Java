//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            System.out.println("Hello World");
//            MyInter inter = new MyInterImpl();
//            inter.sayHello();

//              MyInter i = new MyInter(){
//                  @Override
//                  public void sayHello() {
//                      System.out.println("hello from Anonymous class");
//                  }
//              };
//
//              i.sayHello();

            //using our interface with the help of lambda
            MyInter i = ()->{
                System.out.println("hello from Lambda");
            };
            i.sayHello();
    }
}