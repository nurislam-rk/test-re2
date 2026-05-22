package exception;

public class main2 {
    public static void main(String[] args) {
        try {
            Triangle t1 = new Triangle(-1, 2, 3);
            System.out.println("Perimetr is " + t1.getPerimetr());
        } catch (TriangleNegativeSideException e) {
            System.out.println("TriangleNegativeSideException is caught");
        }
    }
}
