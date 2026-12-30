package work;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

public class StreamObject {
    public static void main(String[] args) {
        //Stream API - collection process
        // collection / group of objects

        //1 - Blank Stream
        Stream<Object> emptyStream = Stream.empty();
        emptyStream.forEach(System.out::println);

        //2 - Stream from array, object, collection
        String names[] = {"Aniket", "Jay", "Lucky", "Abhijeet"};
        Stream<String> streamNames = Stream.of(names);
        streamNames.forEach(e -> System.out.println(e));

        //3 - Builder Pattern
        Stream<Object> streamBuilder = Stream.builder().build();

        //4 -
        IntStream streamArray = Arrays.stream(new int[]{1, 2, 3});
        streamArray.forEach(System.out::println);

        // 5 - List, Set
        List<Integer> list2 = new ArrayList<>();
        list2.add(32);
        list2.add(54);
        list2.add(22);
        list2.add(37);
        list2.add(76);
        list2.add(77);

        Stream streamList = list2.stream();
        streamList.forEach(System.out::println);
    }
}
