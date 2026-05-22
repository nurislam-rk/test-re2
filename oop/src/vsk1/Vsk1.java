package vsk1;

import java.util.Arrays;

/*public class Vsk1 {
    public static void main(String[] args) {
        Person[] people = {new Person("Nurisalm","Rakhatuly",17),
        new Person("Bekarys","Zaulanbay",17),
        new Person("David","Yakubov",19)};

        for (Person x:people){
            System.out.println(x.toString());
        }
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
}*/

//task2
/*public class Vsk1 {
    public static void main(String[] args) {
        Animal ant = new Ant("Ant",1);
        Animal zebra = new Zebra("Zebra",3);
        Animal wolf = new Wolf("Wolf",4);

        Animal[] animals = {ant,zebra,wolf};

        for (Animal x:animals){
            System.out.println(x.toString());
        }

        ant.run();
        wolf.eat();
    }
}

class Animal{
    String type;
    int age;

    public Animal(String type,int age){
        this.type = type;
        this.age = age;
    }

    public void run(){
        System.out.println("Animal is running");
    }

    public void eat(){
        System.out.println("Animal is eating");
    }
}

class Ant extends Animal{

    public Ant(String type,int age){
        super(type,age);
    }

    @Override
    public void run(){
        System.out.println("Ant is running");
    }

    @Override
    public void eat(){
        System.out.println("Ant is eating");
    }

    @Override
    public String toString() {
        return "Ant{" +
                "age='" + age + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}

class Zebra extends Animal{

    public Zebra(String type,int age){
        super(type,age);
    }

    @Override
    public void run(){
        System.out.println("Zebra is running");
    }

    @Override
    public void eat(){
        System.out.println("Zebra is eating");
    }

    @Override
    public String toString() {
        return "Zebra{" +
                "type='" + type + '\'' +
                ", age='" + age + '\'' +
                '}';
    }
}

class Wolf extends Animal{

    public Wolf(String type,int age){
        super(type,age);
    }

    @Override
    public void run(){
        System.out.println("Wolf is running");
    }

    @Override
    public void eat(){
        System.out.println("Wolf is eating");
    }

    @Override
    public String toString() {
        return "Wolf{" +
                "age='" + age + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}*/

//task3
/*public class Vsk1 {
    public static void main(String[] args) {
        Human anna1 = new Anna("Anna",7);
        Human anna2 = new Anna("Anna",15);
        Human donald1 = new Donald("Donald",28);
        Human donald2 = new Donald("Trump",54);
        Human benedict1 = new Benedict("Benedict",78);
        Human benedict2 = new Benedict("Benedict",3);

        Human[] humans = {anna1,anna2,donald1,donald2,benedict1,benedict2};

        for (Human x:humans){
            if(x instanceof Anna){
                System.out.println(x.toString());
            }
            if(x instanceof Donald){
                System.out.println(x.toString());
            }
        }
     }
}
abstract class Human{
    String name;
    int age;

    public Human(String name,int age){
        this.name = name;
        this.age = age;
    }

    public abstract void sleep();
    public abstract void run();
}

class Anna extends Human{

    public Anna(String name,int age){
        super(name,age);
    }

    @Override
    public void sleep(){
        System.out.println("Anna is sleeping");
    }

    @Override
    public void run(){
        System.out.println("Anna is running");
    }

    @Override
    public String toString() {
        return "Anna{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}

class  Donald extends Human{

    public  Donald(String name,int age){
        super(name,age);
    }

    @Override
    public void sleep(){
        System.out.println("Donald is sleeping");
    }

    @Override
    public void run(){
        System.out.println("Donald is running");
    }

    @Override
    public String toString() {
        return "Donald{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}

class Benedict  extends Human{

    public Benedict(String name,int age){
        super(name,age);
    }

    @Override
    public void sleep(){
        System.out.println("Benedict is sleeping");
    }

    @Override
    public void run(){
        System.out.println("Benedict is running");
    }

    @Override
    public String toString() {
        return "Benedict{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}*/



//task4
/*public class Vsk1 {
    public static void main(String[] args) {
        Person person1 = new Person("Ali","Okapov","Kazakhstan",29);
        Person person2 = new Person("Maik","Taison","USA",37);
        Person person3 = new Person("Taison","Fury","USA",32);
        Person person4 = new Person("Gervonta","Davis","USA",28);
        Person person5 = new Person("Danil","Alexsandrov","Russa",29);

        Person[] people = {person1,person2,person3,person4,person5};

        Arrays.sort(people);
        for (Person x:people){
            System.out.println(x.toString());
        }
    }
}
class Person implements Sleepable, Walkable, Comparable<Person> {
    String name;
    String surname;
    String citizenship;
    int age;

    public Person(String name,String surname,String citizenship,int age){
        this.name = name;
        this.surname =surname;
        this.citizenship = citizenship;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", citizenship='" + citizenship + '\'' +
                '}';
    }

    @Override
    public void sleep() {
        System.out.println(name + " " + surname + "is sleeping");
    }

    @Override
    public void walk() {
        System.out.println(name + " " + surname + "is walking");
    }

    @Override
    public int compareTo(Person p) {
        if (this.age > p.age){
            return 1;
        } else if (this.age == p.age) {
            return 0;
        }else {
            return -1;
        }
    }
}*/




//Это интерфейсы 4 задания, я написал их как комментарий потму что отправил все в одном файле!!!
/*
package vsk1;

public interface Sleepable {
    public abstract void sleep();
}
 */

/*
package vsk1;

public interface Walkable {
    public abstract void walk();
}
 */

