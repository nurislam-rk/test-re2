public class lesson2 {
    public static void main(String[] args) {
        Person nurislam = new Person("Nurislam","Rakhatuly",17,80,183);
        Person mark = new Person("mark","ivanov",24,75);
        mark.setHeight(174);
        System.out.print(mark.getHeight());

        System.out.print(nurislam.toString());
    }
}
class Person{
    private String name;
    private String surname;
    private int age;
    private int weight;
    private int height;

    public Person(){}

    public Person(String name, String surname, int age, int weight, int height) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.height = height;
        this.weight = weight;
    }

    public Person(String name, String surname, int age, int weight){
            this.name = name;
            this.surname = surname;
            this.age = age;
            this.weight = weight;
    }

    public void setHeight(int height){
        this.height = height;
    }
    public int getHeight(){
        return height;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", weight=" + weight +
                ", height=" + height +
                '}';
    }
}