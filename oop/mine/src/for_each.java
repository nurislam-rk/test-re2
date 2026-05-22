public class for_each {
    public static void main(String[] args) {
        int[] arr = new int[30];
        arr[0] = 2;
        arr[1] = 5;
        arr[2] = 78;
        arr[5] = 9;

        /*for(int i=0;i<30;i++){
            System.out.print(arr[i] + "\t");
        }*/

        for(int x:arr){
            System.out.print(x + "\t");
        }

        System.out.println();
        int[][] matrix = {
                {1,2,3},
                {1,2,3},
        };

        for(int array[]:matrix){
            for(int y:array) {
                System.out.print(y + "\t");
            }
            System.out.print("\n");
        }
    }
}
