package interfacee;

public class lesson5 {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Cat cat = new Cat();
        Dog dog = new Dog();
        Ant ant =new Ant();

        Animal[] animals = {animal,dog,cat,ant};

        for (Animal x:animals){
            if (x instanceof Sleepable){
                ((Sleepable) x).sleep();
            }
        }

        for (Animal x:animals){
            if (x instanceof Eatable){
                ((Eatable) x).eat();
            }
        }
    }
}
class Animal {
    public void eat() {
        System.out.println("Animal is eating");
    }
}
class Cat extends Animal implements Sleepable, Eatable{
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

    @Override
    public void snooze() {
        System.out.println("Cat is snoozing");
    }
}
class Dog extends Animal implements Sleepable, Eatable{

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping");
    }

    @Override
    public void snooze() {
        System.out.println("Dog is snoozing");
    }

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }
}
class Ant extends Animal implements Eatable{
    @Override
    public void eat() {
        System.out.println("Ant is eating");
    }
}
