package abstract_classes;

public class lesson4 {
    public static void main(String[] args) {
        Animal animal = new Animal() {
            @Override
            public void eat() {

            }

            @Override
            public void sleep() {

            }
        };
        animal.eat();
        Animal cat = new Cat();
        cat.eat();
        ((Cat)cat).makeSound();
        Animal dog = new Dog();
        dog.eat();
    }
}
abstract class Animal {
    public abstract void eat();

    public abstract void sleep();

}
class Cat extends Animal {
    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }
    @Override
    public void sleep() {
        System.out.println("Cat is sleeping");
    }
    public void makeSound() {
        System.out.println("cat is myaukaet");
    }
}
class Dog extends Animal {
    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }
    @Override
    public void sleep() {
        System.out.println("Dog is sleeping");
    }
}
