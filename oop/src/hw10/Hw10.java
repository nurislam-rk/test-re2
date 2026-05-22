package hw10;

import java.util.*;

//task1 and 2
/*
public class Hw10 {
    public static void main(String[] args) {
        SumOperator sumOperator = new SumOperator();
        System.out.println(sumOperator.getSum(7,3));

        PowerOperation powerOperation = new PowerOperation();
        System.out.println(powerOperation.getPower(2,3));
    }
}

interface Operator{
    int toOperator(int a, int b);
}

class SumOperator {
    public int getSum(int a, int b){
        Operator o = (x, y) -> x + y;
        return o.toOperator(a,b);
    }
}

class PowerOperation{
    public int getPower(int a, int b){
        Operator o = (x, y) -> (int ) Math.pow(x,y);
        return o.toOperator(a,b);
    }
}   */

//task 3 and 4
/*
public class Hw10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Write a sum of number:");
        int n = input.nextInt();

        ArrayList<Integer> even_numbers = new ArrayList<>();

        for (int i = 1;i<=n;i++){
            System.out.println(i+" number:");
            int numer =input.nextInt();
            even_numbers.add(numer);
        }

        even_numbers.stream()
                .filter(x -> x%2==0)
                .forEach(x -> System.out.print(x + " "));

        System.out.println();
        int max = even_numbers.stream()
                .max(Integer::compareTo)
                .orElseThrow();  // если не писать выходит ошибка

        System.out.println("Максимум: " + max);
    }
} */

//task5
public class Hw10 {
    public static void main(String[] args) {
        List<Person> personList = Arrays.asList(new Person("Nurislam",19,"Almaty")
        ,new Person("Sultan",15,"Turkestan")
        ,new Person("Erasyl",21,"Almaty")
        ,new Person("Rakhat",42,"Aqtobe")
        ,new Person("Alibi",17,"Oral"));

        PersonFilter personFilter = new PersonFilter();
        System.out.println(personFilter.filterPerson(personList));
    }
}

class Person{
    private String name;
    private int age;
    private String city;

    public Person(String name,int age,String city){
        this.name =name;
        this.age = age;
        this.city =city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}

class PersonFilter{
    public List<Person> filterPerson(List<Person> persons){
        List<Person> personList2 = new ArrayList<>();
        persons.stream()
                .filter(x -> x.getAge() >18)
                .filter(x -> x.getCity() == "Almaty")
                .forEach(x -> personList2.add(x));

        return personList2;
    }
}