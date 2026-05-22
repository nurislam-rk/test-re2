package exception;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class lesson6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Enter a");
                int a = input.nextInt();
                System.out.println("Enter b");
                int b = input.nextInt();
                int div = div(a, b);
                System.out.println(div);
            } catch (ArithmeticException | InputMismatchException e) {
                System.out.println("ArithmeticException caught");
            } catch (IOException e) {
                System.out.println("IOException caught");
            } catch (Exception e) {
                System.out.println("Exception caught");
            }finally {
                System.out.println("Finally is done");
            }
        }
    }
    public static int div(int a,int b)  throws IOException{
        if(a == 1) throw new IOException();

        int div = a / b;
        return div;
    }

}
