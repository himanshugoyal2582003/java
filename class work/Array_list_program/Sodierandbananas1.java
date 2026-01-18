import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int w = sc.nextInt();
        int price =0;
        
        for(int i =1 ; i<=w ; i++){
            price = k*i + price ;
        }
        w=price-n;
        if(w>0){System.out.println(w);}
        else{System.out.println("0");}
        
    }
}