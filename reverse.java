import java.util.*;

class reverse {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter index");
        int index = scanner.nextInt();
        int [] arr = new  int[index];
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<index; i++){
            arr[i] = scanner.nextInt();
            list.add(arr[i]);
        }


        
        int[] rev = new int[arr.length];

        for(int i=0 ; i< arr.length ; i++){
            rev[i]= arr[arr.length -1 -i];
        }
        



        Collections.reverse(list);




        if(arr.length>0){
         for(int i : rev){
            System.out.println("index :"+ i);

         for(int j : list){
            System.out.println("index :" + j);
         }
        }
        
    }

    }
}