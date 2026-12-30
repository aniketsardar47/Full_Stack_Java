package work;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMain1 {
    public static void main(String[] args) {

        //Create a List and Filter all even numbers from list
        List<Integer> list1 = List.of(2,3,5,4,6,8,33);

        List<Integer> list2 = new ArrayList<>();
        list2.add(32);
        list2.add(54);
        list2.add(22);
        list2.add(37);
        list2.add(76);
        list2.add(77);


        List<Integer> list3 = Arrays.asList(23,576,34,22,34,21);


        //List1
        //Without Stream
        List<Integer> listEven = new ArrayList<>();

        for(int i: list1){
            if(i%2 == 0){
                listEven.add(i);
            }
        }

        System.out.println(list1);
        System.out.println(listEven);

        //Using Streams
//        Stream<Integer> stream = list1.stream();
//        List<Integer> listEven2 = stream.filter(i->i%2==0).collect(Collectors.toList());
//        System.out.println(listEven2);

         List<Integer> listEven2 =  list1.stream().filter(i->i%2==0).collect(Collectors.toList());
        System.out.println(listEven2);

        list1.stream().filter(i-> i > 5).forEach(System.out::println);


    }
}
