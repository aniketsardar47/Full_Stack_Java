package work;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Methods {
    public static void main(String[] args) {



        //Filter(Predicate)
                //boolean value function
                // e-> e>10
//        List<String> names = List.of("Aman","Aniket","Raj","Yash","Banty");
//        System.out.println("Filter Example");
//        names.stream().filter(e->e.startsWith("A")).forEach(System.out::println);

        //map(function)
        /*
            each element operation
            eg. if we want to take element and square it then it can be use instead of filter
         */
        List<Integer> numbers = Arrays.asList(2,3,4,5);
//        System.out.println("Map Example");
//        numbers.stream().map(e->e*e).forEach(System.out::println);

        //Sort
//        System.out.println("Sort Example");
//        numbers.stream().sorted().forEach(System.out::println);

        // Min
//        Integer integer = numbers.stream().min((x,y)-> x.compareTo(y)).get();
//        System.out.println(integer);

        //Max
//        Integer integer = numbers.stream().max((x,y)-> x.compareTo(y)).get();
//        System.out.println(integer);


    }
}
