package proj;

public class Main {
    public static void main(String[] args) {
        Calculator<Integer> calculator = new Calculator();
        System.out.println(calculator.add(1,3));
        Calculator<Double> calculator2 = new Calculator();
        System.out.println(calculator2.add(2.4,5.3));
    }
}
