public class lesson1 {
    public static void main(String[] args) {
        Table first = new Table();
        first.color = "White";
        first.height = 80;
        first.weight = 10;
        System.out.println(first.color);
        first.hold();

        Table second = new Table();
        second.color = "Black";
        second.height = 90;
        second.weight = 20;
        System.out.println(second.height);
        second.hold();
    }
}

class Table{
    int weight;
    int height ;
    String color ;

    public void hold(){
        System.out.println("table is holding");
    }
}
