package generics;

public class Person <T, U>{
    T name;
    T surname;
    U age;

    public Person(){}
    public Person(T name,T surname,U age){
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public U getAge() {
        return age;
    }

    public void setAge(U age) {
        this.age = age;
    }

    public T getName() {
        return name;
    }

    public void setName(T name) {
        this.name = name;
    }

    public T getSurname() {
        return surname;
    }

    public void setSurname(T surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name=" + name +
                ", surname=" + surname +
                '}';
    }
}
