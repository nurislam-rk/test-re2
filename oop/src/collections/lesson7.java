package collections;

import java.util.ArrayList;
import java.util.Vector;

public class lesson7 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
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
