import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int with = scan.nextInt();
        double amm = scan.nextDouble();
        if(with%5==0&&with<amm+0.5){
            System.out.printf("%.2f%n",amm-0.50-(double)with );
        }else{
            System.out.printf("%.2f%n",amm );
        }
    }
}