package vsk2;

import java.util.*;
import java.util.stream.Collectors;

//task1
/*
public class Vsk2 {
    public static void main(String[] args) {
        Random random = new Random();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0;i<10;i++){
            list.add(random.nextInt(1,30));
        }

        Collections.sort(list);

        for (int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
    }
}  */

//task2
/*
public class Vsk2 {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        Random random = new Random();
        for(int i = 0;i<10;i++){
            stack.push(random.nextInt(1,30));

        }
        System.out.println("Все элементы"+stack);
        for(int i = 0;i<3;i++){
            stack.pop();
        }
        System.out.println(stack.pop());


    }
} */
//task3
/*
public class Vsk2 {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Denid",18);
        map.put("Nurislam",18);
        map.put("David",20);
        map.put("Erasyl",25);
        map.put("Vika",23);
        map.put("Esen",40);
        map.put("Alisher",31);
        map.put("Serdar",28);

        for (String name: map.keySet()){
            System.out.println(name);
        }
    }
} */

//task4

public class Vsk2 {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        Person person1 = new Person("Nurislam","Rakhatuly",40);
        Person person2 = new Person("Denis","Ligay",19);
        Person person3 = new Person("David","Yakubov",20);
        Person person4 = new Person("Asanali","Talgatuly",25);
        Person person5 = new Person("Adil","Onalbai",35);
        people.add(person1);
        people.add(person2);
        people.add(person3);
        people.add(person4);
        people.add(person5);


        //task a
        System.out.println("длина имени не превышает 5 букв:");
        List<String> list = people.stream()
                .filter(x -> x.getName().length() <=5)
                .map(x -> x.getName())
                .collect(Collectors.toList());
        System.out.println(list);

        System.out.println();

        //task b
        System.out.println("имена чьи возраста больше или равно 35 годам:");
        people.stream()
                .filter(x -> x.getAge() >= 35)
                .map(x -> x.getName())
                .collect(Collectors.toList())
                .forEach(x -> System.out.print(x + " "));

    }
}
class Person{
    String name;
    String surname;
    int age;

    public Person(String name , String surname ,int age){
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
                "age=" + age +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
