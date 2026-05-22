import java.util.Random;
public class Ragged_array {
    public static void main(String[] args) {

        Random random = new Random();

        int[][] matrix = {
                {1, 2, 35, 5, 6},
                {5, 6, 78, 9},
                {7, 8, 4},
                {6}
        };



        int[][] matrix2 = new int[5][];
        matrix2[0] = new int[5];
        matrix2[1] = new int[4];
        matrix2[2] = new int[1];

        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < 5; j++) {
                matrix2[i][j] = random.nextInt(1, 10);
                System.out.print(matrix2[i][j] + "\t");
            }
            System.out.print("\n");
        }
        for (int i = 1; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                matrix2[i][j] = random.nextInt(1, 10);
                System.out.print(matrix2[i][j] + "\t");
            }
            System.out.print("\n");
        }
        for (int i = 2; i < 3; i++) {
            for (int j = 0; j < 1; j++) {
                matrix2[i][j] = random.nextInt(1, 10);
                System.out.print(matrix2[i][j] + "\t");
            }
            System.out.print("\n");
        }
    }
}
