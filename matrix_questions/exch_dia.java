public class exch_dia {
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6},{7,8,9}};
       

        for(int i =0 ; i< matrix1.length; i++){
                int temp = matrix1[i][matrix1.length - 1 - i];
                matrix1[i][matrix1.length - 1 - i] = matrix1[i][i];
                matrix1[i][i] = temp;
        }
        
        for(int i =0 ; i< matrix1.length; i++){
            for(int j =0 ; j< matrix1.length ; j++){
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }
    }
}