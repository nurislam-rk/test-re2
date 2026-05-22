package Stream_API;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Objects {
    public static void main(String[] args) {
        Person p1 = new Person("Jennifer","Lopezova",78);
        Person p2 = new Person("Georgina","Rodriqez",23);
        Person p3 = new Person("Leonid","Messiev",38);
        Person p4 = new Person("Cristian","Ronaldov",38);
        Person p5 = new Person("Leonardo","Dicaprio",20);

        List<Person> personList = Arrays.asList(p1,p2,p3,p4,p5);
        List<Person> temp = new ArrayList<>();
        for (int i= 0;i<personList.size();i++){
            if (personList.get(i).getAge() < 30){
                temp.add(personList.get(i));
            }
        }
        for (Person p:temp){
            System.out.println(p);
        }

        System.out.println();

        List<Person> temp2 = personList.stream()
                .filter(x -> x.getAge() <40)
                .filter(x -> x.getName().startsWith("L"))
                .collect(Collectors.toList());
        temp2.stream().forEach(x -> System.out.println(x));

        System.out.println();

        List<String> temp3 = personList.stream()
                .filter(x -> x.getAge() <40)
                .filter(x -> x.getName().startsWith("L"))
                .map(x -> x.getName())
                .collect(Collectors.toList());
        temp3.stream().forEach(x -> System.out.println(x));
    }
}
class Person{
    String name;
    String surname;
    int age;

    public Person(String name,String surname,int age){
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
