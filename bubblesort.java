import java.util.*;

class Bubblesort {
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
       



        for(int i =0 ; i<arr.length-1;i++){
            for(int j =0 ; j<arr.length -1 ; j++){
                if(arr[j]> arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                }
            }
        }


        Collections.sort(list);





        if(arr.length>0){
         for(int i : arr){
            System.out.println("index :"+ i);

         for(int j : list){
            System.out.println("index :" + j);
         }
        }
        
    }

    }
}