package generics;

public class lesson9 {
    public static void main(String[] args) {
        check(12,30);
        check(1.2 ,4.6, "as");

        Person<String,Integer> p = new Person("Timur","Eslamgaliev",20);
        System.out.println(p.getName());
        System.out.println(p.getSurname());
        System.out.println(p.getAge());
    }

    public static void check(Integer a,Integer b) {
        System.out.println(a + " " + b);
    }
    public static <T, U> void check(T a,T b,U c) {
        System.out.println(a + " " + b);
    }
}
