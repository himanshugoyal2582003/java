public class minor_diasum{
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6},{7,8,9}};
        int sum = 0;

        for(int i =0 ; i< matrix1.length; i++){
                sum += matrix1[i][matrix1.length - 1 - i];
        }
        
        System.out.println( sum);
    }
}