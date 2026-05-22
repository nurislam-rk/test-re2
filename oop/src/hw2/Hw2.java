package hw2;

public class Hw2 {
    public static void main(String[] args) {
        Car[] cars = {new Car("bmw","m5",250,2011,2.5),
        new Toyota("toyota","g7",200,2013,1.6,"japan"),
        new Mercedes("mercedes","maybach",300,2024,3.0,"S Class")};

        for(Car x:cars){
            x.ride();
        }

        System.out.println();

        Sportsman sportsman = new Sportsman("Timur Yeslamgliev",33,"Kazakhstan");
        Gymnast gymnast =new Gymnast("Polina Astahova",18,"Ukraine",166,56,"free-style");
        Footballer footballer = new Footballer("Erling Holann",24,"Norway","The central attacker","Manchester City");
        Swimmer swimmer =new Swimmer("Micheal Phelps",39,"USA","free-slyle olympic",2.48);
        OlimpicGames olimpicGames = new OlimpicGames("Astana",2025,gymnast,footballer,swimmer);
        olimpicGames.showAllData();
    }
}
class Car{
    String name;
    String model;
    int maxSpeed;
    int year;
    double volume;

    public Car(){}
    public Car(String name,String model,int maxSpeed,int year,double volume){
        this.name = name;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.year = year;
        this.volume = volume;
    }

    public void ride(){
        System.out.println("Car is riding - "+maxSpeed+"km/h, "+year+"year, "+volume+"volume");
    }

}
class Toyota extends Car{
    String manufacturer;

    public Toyota(String name,String model,int maxSpeed,int year,double volume,String manufacturer){
        super(name, model, maxSpeed, year, volume);
        this.manufacturer = manufacturer;
    }

    @Override
    public void ride(){
        System.out.println("Toyota is riding - "+maxSpeed+"km/h, "+year+"year, "+volume+"volume,"+" manufacturer "+manufacturer);
    }

}
class Mercedes extends Car {
    String classType;

    public Mercedes(String name,String model,int maxSpeed,int year,double volume,String classType){
        super(name, model, maxSpeed, year, volume);
        this.classType = classType;
    }

    @Override
    public void ride(){
        System.out.println("Mercedes is riding - "+maxSpeed+"km/h, "+year+"year, "+volume+"volume,"+" classType "+classType);
    }
}


//task2
class Sportsman{
    String fullName;
    int age;
    String country;

    public Sportsman(String fullName,int age,String country){
        this.fullName = fullName;
        this.age = age;
        this.country = country;
    }

    public void play(){
        System.out.println(fullName+" "+age+" "+country+" is playing");
    }


}
class Gymnast extends Sportsman{
    int height;
    int weight;
    String style;

    public Gymnast(String fullName,int age,String country,int height,int weight,String style){
        super(fullName,age,country);
        this.height = height;
        this.weight = weight;
        this.style = style;
    }

    @Override
    public void play(){
        System.out.println(fullName+" "+age+" "+country+" is playing,"+height+" height,"+weight+" weight,"+style+" style");
    }

}
class Footballer extends Sportsman{
    String position;
    String club;

    public Footballer(String fullName,int age,String country,String position,String club){
        super(fullName,age,country);
        this.position = position;
        this.club = club;
    }

    @Override
    public void play(){
        System.out.println(fullName+" "+age+" "+country+" is playing,"+position+" position,"+club+" club");
    }

}
class Swimmer extends Sportsman{
    String style;
    double recordTime;

    public Swimmer(String fullName,int age,String country,String style,double recordTime){
        super(fullName,age,country);
        this.style = style;
        this.recordTime = recordTime;
    }

    @Override
    public void play(){
        System.out.println(fullName+" "+age+" "+country+" is playing,"+recordTime+" recordTime,"+style+" style");
    }

}
class OlimpicGames{
    private String city;
    private int year;
    private Gymnast gymnast;
    private Footballer footballer;
    private Swimmer swimmer;

    public OlimpicGames(){}

    public OlimpicGames(String city,int year, Gymnast gymnast,Footballer footballer,Swimmer swimmer){
        this.city = city;
        this.year = year;
        this.gymnast = gymnast;
        this.footballer = footballer;
        this.swimmer = swimmer;
    }

    public void showAllData(){
        gymnast.play();
        footballer.play();
        swimmer.play();
    }

}

