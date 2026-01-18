import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String in = scan.nextLine();
        String[] arr = in.split(" ");
        int c=arr[0].length() ;
        int ele=0;
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i].length()<c){
                c=arr[i].length();
                ele=i;
            }
        }
        System.out.println(arr[ele]);
    }
}