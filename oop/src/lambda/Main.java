package lambda;

public class Main {
    public static void main(String[] args) {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Im running");
            }

            @Override
            public void accelerate() {
                System.out.println("Im accelerate");
            }
        };

        /*Runnable r2 = () -> System.out.println("Im running");  error  // Потому что lambda мы можем использовать
        , если у интерфейса только один метод как в Walkable  */

        Walkable w = (x) -> {
            System.out.println("Im walking from lambda " + x);
        };
        w.walk(20);

        Sleepable s = () -> System.out.println("Im sleeping");
        s.sleep();


        r.run();
        r.accelerate();
    }
}

//@FunctionalInterface   error  // для FunctionalInterface должен быть только один метод
interface Runnable{
    void run();
    void accelerate();
}

@FunctionalInterface
interface Walkable{
    void walk(int x);
}

@FunctionalInterface
interface Sleepable{
    void sleep();
}
