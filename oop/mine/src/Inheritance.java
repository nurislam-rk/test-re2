public class Inheritance {
    public static void main(String[] args) {

        Animal animal = new Animal("denis", "korean", 54);
        Cat cat = new Cat("siamsky", "Tigr", 5, 100);


    }
}
class Animal {
    String name;
    String type;
    int weight;

    public Animal(String name, String type, int weight) {
        System.out.println("Animal constuctor");
        this.name = name;
        this.type = type;
        this.weight = weight;
    }

    public void eat() {
        System.out.println("Animal is eating");
    }

    public void move() {
        System.out.println("Animal is moving");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}
class Cat extends Animal {
    int age;

    public Cat(String type, String name, int age, int weight) {
        super(name, type, weight);
        System.out.println("Cat constuctor");
        this.age = age;
    }

    public void makeSound() {
        System.out.println("cat is myaukaet");
    }

    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
class Manul extends Cat {
    String color;

    public Manul(String type, String name, int age, int weight, String color) {
        super(name, type, weight, age);
        System.out.println("Manul constuctor");
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}



