public class sum_col_row{
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6},{7,8,9}};
        int sum=0;

        for(int i =0 ; i< matrix1.length; i++){
            for(int j =0 ; j< matrix1.length ; j++){
                sum += matrix1[i][j] ;
            }
            System.err.println("sum of row " + i + " is " + sum);
            sum = 0;
        }

        for(int i =0 ; i< matrix1.length; i++){
            for(int j =0 ; j< matrix1.length ; j++){
                sum += matrix1[j][i] ;
            }
            System.err.println("sum of col " + i + " is " + sum);
            sum = 0;
        }
        
       
            
        
    }
}