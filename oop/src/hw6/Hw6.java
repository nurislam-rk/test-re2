package hw6;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

//task1
/*public class Hw6 {
    public static void main(String[] args) {
        while (true) {
            try {
                Scanner input = new Scanner(System.in);
                System.out.println("Введите первое целое число a = ");
                int a = input.nextInt();
                System.out.println("Введите второе целое число b = ");
                int b = input.nextInt();
                System.out.println("Сумма ваших цисел равна " + sum(a, b));
                break;
            } catch (InputMismatchException e) {
                System.out.println("Введите целые цисла еще раз !!!");
            }
        }
    }
    public static int sum(int a, int b) throws InputMismatchException{
        return a + b;
    }
}*/

//task2
/*public class Hw6 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);
        int[] arr = new int[20];
        for (int i=0;i < 20;i++){
            arr[i] = random.nextInt(0, 90);
            System.out.print(arr[i] + "\t");
        }
        System.out.println();

        while (true) {
            try {
                System.out.println("Введите индекс массива = ");
                int a = input.nextInt();
                int b = 0;
                for (int i = 0; i < a + 1; i++) {
                    b = arr[i];
                }
                System.out.println(b);
                break;
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Указанный индекс выходит за пределы массива, Введите индекс еще раз !!!");
            }
        }
    }
}*/

//task3
public class Hw6 {
    public static void main(String[] args) {
        try {
            Triangle t1 = new Triangle(4,1,6);
            System.out.println("Triangle can be created using these side :"+t1.getSide1()+", "+t1.getSide2()+", "+t1.getSide3());
        } catch (IllegalTriangleException e) {}
        try {
            Triangle t2 = new Triangle(7,8,9);
            System.out.println("Triangle can be created using these side :"+t2.getSide1()+", "+t2.getSide2()+", "+t2.getSide3());
        } catch (IllegalTriangleException e) {}
        try {
            Triangle t3 = new Triangle(4,5,6);
            System.out.println("Triangle can be created using these side :"+t3.getSide1()+", "+t3.getSide2()+", "+t3.getSide3());
        } catch (IllegalTriangleException e) {}try {
            Triangle t4 = new Triangle(0,1,7);
            System.out.println("Triangle can be created using these side :"+t4.getSide1()+", "+t4.getSide2()+", "+t4.getSide3());
        } catch (IllegalTriangleException e) {}
        try {
            Triangle t5 = new Triangle(10,12,15);
            System.out.println("Triangle can be created using these side :"+t5.getSide1()+", "+t5.getSide2()+", "+t5.getSide3());
        } catch (IllegalTriangleException e) {}


    }
}

class Triangle{
    double side1;
    double side2;
    double side3;

    public Triangle(double side1,double side2,double side3) throws IllegalTriangleException{
        if(side1 + side2 < side3 || side1 + side3 < side2 || side3 + side2 < side1){
            throw new IllegalTriangleException();
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getSide1() {
        return side1;
    }

    public void setSide1(double side1) {
        this.side1 = side1;
    }

    public double getSide2() {
        return side2;
    }

    public void setSide2(double side2) {
        this.side2 = side2;
    }

    public double getSide3() {
        return side3;
    }

    public void setSide3(double side3) {
        this.side3 = side3;
    }
}

class  IllegalTriangleException extends Exception{
    public IllegalTriangleException(){
        System.out.println("Triangle can not be created using these side");
    }
}
