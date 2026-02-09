import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        ArrayList<Integer> arr1 = new ArrayList<>();
        for(int i =0 ; i< n ; i++){
            arr1.add(scan.nextInt());
        }
        int m = scan.nextInt();
        ArrayList<Integer> arr2 = new ArrayList<>();
        for(int i =0 ; i< m ; i++){
            arr2.add(scan.nextInt());
        }
       arr1.retainAll(arr2);
        if(arr1.size()==0){System.out.println("-1");}
        else{
            for(Integer i : arr1){
                System.out.println(i );
            }
        }
       
        
    }
}