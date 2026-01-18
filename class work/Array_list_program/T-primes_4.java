import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for(int i =0 ; i<n; i++){
            arr[i]=scan.nextInt();
        }
        for(int i =0 ; i<n; i++){
            int c=0 ;
            for(int j=1 ; j<=arr[i];j++){
                if(arr[i]%j==0){c++;}
            }
            if(c==3){System.out.println("YES");}else{System.out.println("NO");}
        }
    }
}