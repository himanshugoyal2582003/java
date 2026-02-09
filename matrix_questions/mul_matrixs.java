public class mul_matrixs{
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] matrix2 = {{9,8,7},{6,5,4},{3,2,1}};
        int[][] matrix3 = new int[3][3];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix2[0].length; j++) {
                for (int k = 0; k < matrix1[0].length; k++) {
                    matrix3[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        
        for(int i =0 ; i< matrix3.length; i++){
            for(int j =0 ; j< matrix3[i].length ; j++){
                System.out.print(matrix3[i][j] + " ");
            }
            System.out.println();
        }
    }
}