import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        int[] arr = new int[a];
        for(int i =0 ; i<a ; i++){
            arr[i]=scan.nextInt();
        }
        int b=0;
        for(int i=1 ; i<= a;i++){
            if(a%i==0){ b=b+ arr[i-1]*arr[i-1]; 
                      
                      }
        }
        System.out.println(b);
    }
}