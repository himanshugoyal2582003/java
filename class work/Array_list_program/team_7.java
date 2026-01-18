import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int c=0 ;
        for(int i=0 ; i< n ; i++){
            int a = scan.nextInt();
            int b = scan.nextInt();
            int d = scan.nextInt();
            if(a+b+d >= 2){
                c++;
            }
            
        }
        System.out.println(c);
    }
}