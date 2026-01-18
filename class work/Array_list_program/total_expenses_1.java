import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] price = new int[n];
        int[] item = new int[n];
        for(int i=0 ; i< n ; i++){
            price[i]=scan.nextInt();
            item[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++){
            if(price[i]>=1000){
                System.out.printf("%.6f%n",(double)price[i]*item[i]*0.9);
            }else{
                System.out.printf("%.6f%n",(double)price[i]*item[i]);
            }
        }
    }
}