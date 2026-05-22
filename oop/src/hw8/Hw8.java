package hw8;

import java.util.*;

//task1

/*public class Hw8 {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0;i<10;i++){
            queue.add(i);
        }
        for (int i = 0;i<2;i++){
            queue.poll();
        }
        System.out.println("3-е число которое было добавлено в очередь = "+queue.poll());
    }
}*/

//task2
/*public class Hw8{
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        Random random = new Random();

        int r,count=0;
        System.out.print("Все элементы :");
        while (count < 15){
            count++;
            r = random.nextInt(0,10);
            set.add(r);
            System.out.print(r + "\t");
        }
        System.out.println("\n");
        System.out.println("Все уникальные элементы массива"+set);
        System.out.println("Количество уникальных элементов :"+set.size());

    }
}*/

//task3
/*public class Hw8 {
    public static void main(String[] args) {
        Map<String,Integer> people = new HashMap<>();
        Random random = new Random();
        for (int i = 0;i<10;i++){
            people.put("Person"+i, random.nextInt(10,90));
        }
        for (String key: people.keySet()){
            System.out.println(key + " " + people.get(key));
        }
    }
}*/

//task4
public class Hw8 {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        Random random = new Random();

        for (int i = 0;i<10;i++){
            people.add(new Person("Person"+i,"Human"+i, random.nextInt(10,90)));
        }

        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return o1.getAge()-o2.getAge();
            }
        });
        for (Person person:people){
            System.out.println(person);
        }
    }
}
class Person{
    String name;
    String surname;
    int age;

    public Person(String name, String surname, int age){
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age='" + age + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
