package sum_demo;

public class Main {
    public static void main(String[] args) {
        sumInter sum = (a,b)->{
            return a+b;
        };

        System.out.println(sum.sum(1,2));
    }
}
