public class ArrayStructure {
    public static void main(String[] args) {
        int[][] A;
        A = new int[3][5];
        int row, col;
        for (row=0; row < 3; row++){
            for (col=0; col < 5; col++){
                System.out.printf("%7d", A[row][col]);
            }
            System.out.println();
        }  
    }
    
}
