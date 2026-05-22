package polymorfism;

public class lesson3 {
    public static void main(String[] args) {
        Animal a = new Animal();
        Animal c = new Cat();
        Animal d = new Dog();

        Cat cc = new Cat();
        cc.makeSound();

        c.eat();


        ((Cat)c).makeSound();

        lesson3.checkEat(a);
        lesson3.checkEat(c);
        lesson3.checkSleep(d);
    }

    public static void checkEat(Animal a){
        if(a instanceof Dog){
            System.out.println("im Dog");
        } else if (a instanceof Cat) {
            System.out.println("im Cat");
        } else if (a instanceof Animal) {
            System.out.println("im Animal");
        }else {
            System.out.println("im someone else");
        }
        a.eat();
    }
    public static void checkSleep(Animal a){
        a.sleep();
    }
}
class Animal {
    public void eat() {
        System.out.println("Animal is eating");
    }

    public void sleep() {
        System.out.println("Animal is sleeping");
    }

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