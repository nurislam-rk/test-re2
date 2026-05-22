package generics;

public class Main2 {
    public static void main(String[] args) {
        Animal cat = new Cat();
        Animal dog = new Dog();
        Human<String> human = new Human();
        Human<String> human2 = new Human();

        human2.x = 12;

        System.out.println(human.x);
        System.out.println(human2.x);

        check(cat);
        check(dog);
        // check(human); error

    }

    public static <T extends Animal> void check(T t) {

    }
}
