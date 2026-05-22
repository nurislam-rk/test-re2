package hw7;

import java.util.ArrayList;
import java.util.LinkedList;

public class linkedlist {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(1,7);

        list.remove(2);

        for (int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
    }
}
