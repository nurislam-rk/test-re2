package hw4;

public class Hw4 {
    public static void main(String[] args) {
        Food Snickers = new Chocolate("Snickers", 380);
        Food Twix = new Chocolate("Twix", 250);
        Food BurgerKing = new Burger("BurgerKing", 2, 2);
        Food McDonalds = new Burger("McDonalds", 3, 1);
        Food CocaCola = new Coke("CocaCola", 1, true);
        Food FuseTea = new Coke("FuseTea", 1.5, false);

        Food[] foods = {Snickers, Twix, BurgerKing, McDonalds, CocaCola, FuseTea};

        int[] max = new int[10];
        int i = 0;
        int p = 0;

        for (Food x : foods) {
            System.out.println(x);
            System.out.println("Calories = "+x.getCalories());
            max[i] = (int) x.getCalories();
            i += 1;
        }

        for (int j = 0; j < 10;j++){
            if(max[j] > p){
                p = max[j];
            }
            else {
                p=p;
            }
        }
        System.out.println("The highest calories = "+p);

    }

}
abstract class Food{
    String name;

    public Food(String name){
        this.name = name;
    }

    public abstract double getCalories();
}
class Chocolate extends Food{
    int weight;

    public Chocolate(String name,int weight){
        super(name);
        this.weight = weight;
    }

    @Override
    public double getCalories(){
        return this.weight*740;
    }

    @Override
    public String toString() {
        return "Chocolate{" +
                "weight=" + weight +
                ", name='" + name + '\'' +
                '}';
    }
}
class Burger extends Food{
    int meatAmount;
    int meatType;

    public Burger(String name,int meatAmount,int meatType){
        super(name);
        this.meatAmount = meatAmount;
        this.meatType = meatType;
    }

    @Override
    public double getCalories(){
        if(meatType == 1){
            return meatAmount * 840;
        } else if (meatType == 2) {
            return meatAmount * 560;
        }
        else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return "Burger{" +
                "meatAmount=" + meatAmount +
                ", meatType=" + meatType +
                ", name='" + name + '\'' +
                '}';
    }
}
class Coke extends Food{
    double volumeLiters;
    boolean isSparkling;

    public Coke(String name,double volumeLiters,boolean isSparkling){
        super(name);
        this.volumeLiters = volumeLiters;
        this.isSparkling = isSparkling;
    }

    @Override
    public double getCalories(){
        if(isSparkling == true){
            return volumeLiters * 400;
        } else if (isSparkling == false) {
            return volumeLiters * 100;
        }else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return "Coke{" +
                "isSparkling=" + isSparkling +
                ", volumeLiters=" + volumeLiters +
                ", name='" + name + '\'' +
                '}';
    }
}

/*public class Hw4 {
    public static void main(String[] args) {
        GoldShape sphere1 = new SphereGold(2.7);
        GoldShape sphere2 = new SphereGold(3.6);
        GoldShape sphere3 = new SphereGold(4);

        GoldShape cube1 = new CubeGold(7);
        GoldShape cube2 = new CubeGold(10);
        GoldShape cube3 = new CubeGold(6);

        GoldShape[] goldShapes = {sphere1,sphere2,sphere3,cube1,cube2,cube3};

        int i = 1;

        for (GoldShape x:goldShapes){
            System.out.println("Price"+i+" ="+x.getPrice());
            i++;
        }
    }
}

abstract class GoldShape{

    public abstract double getVolume();

    public double getPrice(){
        return (getVolume()*250)+1200;
    }
}

class SphereGold extends GoldShape{
    double radius;
    final double p = 3.14;

    public SphereGold(double radius){
        this.radius = radius;
    }

    @Override
    public double getVolume(){
        return (4/3) * p * (Math.pow(radius,3));
    }
}

class CubeGold extends GoldShape{
    double side;

    public CubeGold(double side){
        this.side = side;
    }

    @Override
    public double getVolume(){
        return Math.pow(side,3);
    }
}*/

/*public class Hw4 {
    public static void main(String[] args) {
        Engine ColomboV12 = new FerrariEngine(1.5,12,200);
        Engine F106V8 = new FerrariEngine(2.9,8,170);
        Engine F136V8 = new FerrariEngine(4.2,8,190);
        Engine Flat12 = new FerrariEngine(5.0,12,230);

        Engine GordiniV6 = new RenaultEngine(4.0,1.5,6,150);
        Engine CleonFonte = new RenaultEngine(1.6,4,120);
        Engine FTypeV10 = new RenaultEngine(3.5,10,700);
        Engine Renault16TCe = new RenaultEngine(1.3,1.6,4,150);

        Engine[] engines = {ColomboV12,F106V8,F136V8,Flat12,GordiniV6,CleonFonte,FTypeV10,Renault16TCe};

        for (Engine x:engines){
            System.out.println("maxSpeed = "+x.getMaxSpeed());
        }
    }
}
abstract class Engine{
    double engineVolume;
    int cylinderAmount;
    double engineWeight;

    public Engine(double engineVolume,int cylinderAmount,double engineWeight){
        this.engineVolume = engineVolume;
        this.cylinderAmount = cylinderAmount;
        this.engineWeight = engineWeight;
    }

    public int getCylinderAmount() {
        return cylinderAmount;
    }

    public void setCylinderAmount(int cylinderAmount) {
        this.cylinderAmount = cylinderAmount;
    }

    public double getEngineVolume() {
        return engineVolume;
    }

    public void setEngineVolume(double engineVolume) {
        this.engineVolume = engineVolume;
    }

    public double getEngineWeight() {
        return engineWeight;
    }

    public void setEngineWeight(double engineWeight) {
        this.engineWeight = engineWeight;
    }

    abstract double efficiency();
    abstract double throttleEnergy();
    abstract double breakEnergy();

    double getMaxSpeed(){
        return (throttleEnergy()-breakEnergy())*efficiency();
    }
}

class FerrariEngine extends Engine{

    public FerrariEngine(double engineVolume,int cylinderAmount,double engineWeight){
        super(engineVolume,cylinderAmount, engineWeight);
    }

    @Override
    public double throttleEnergy(){
        return engineVolume * cylinderAmount * 100;
    }

    @Override
    public double breakEnergy(){
        return engineWeight * 2;
    }

    @Override
    public double efficiency(){
        return 0.25;
    }
}

    class RenaultEngine extends Engine{
    double extraTurboEnergy;

    public RenaultEngine(double extraTurboEnergy,double engineVolume,int cylinderAmount,double engineWeight){
        super(engineVolume,cylinderAmount, engineWeight);
        this.extraTurboEnergy = extraTurboEnergy;
    }
    public RenaultEngine(double engineVolume,int cylinderAmount,double engineWeight){
        super(engineVolume,cylinderAmount, engineWeight);
    }

    @Override
    public double throttleEnergy(){
        return  engineVolume*cylinderAmount*110 + extraTurboEnergy;
    }

    @Override
    public double breakEnergy(){
        return engineWeight*2.1;
    }

    @Override
    public double efficiency(){
        return 0.27;
    }
}*/
