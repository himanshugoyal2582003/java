public class eq_matrixs{
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] matrix2 = {{9,8,7},{6,5,4},{3,2,1}};
        int y =0;
        for(int i =0 ; i< matrix1.length; i++){
            for(int j =0 ; j< matrix2.length ; j++){
                if(matrix1[i][j] == matrix2[i][j]){
                    y++;
                };
            }
        }
        
        if(y==9){
            System.out.println("equal");
    }else{
        System.out.println("not equal");}
    }
}