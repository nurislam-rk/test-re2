package generics;

public class Animal {
}
class Cat extends Animal{}

class Dog extends Animal{}

class Human<T>{
    // static T name; error
    // static T surname; error
    static int x;

    public Human(){
        T t = (T)new Object();
    }
}
