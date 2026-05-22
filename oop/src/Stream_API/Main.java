package Stream_API;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,4,-8,16,52,7);
        int count = 0;
        for (int i = 0;i<list.size();i++){
            if (list.get(i) > 0){
                count++;
            }
        }
        System.out.println(count);

        System.out.println();

        long count2 = list.stream()
                .filter(x -> x > 0)
                .count();
        System.out.println(count2);

        System.out.println("\n"+ "\n");
        // task2
        Collections.sort(list);
        for (int i = 0;i<list.size();i++){
            if (list.get(i) > 0 && list.get(i)%2 == 0){
                System.out.println(list.get(i) + " ");
            }
        }

        System.out.println();

        list.stream()
                .filter(x -> x > 0)
                .filter(x -> x%2==0)
                .sorted()
                .forEach(x -> System.out.println(x + " "));
    }
}
