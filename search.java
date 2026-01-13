import java.util.*;

class Search {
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


        int search = scanner.nextInt();
        
        for(int i =0 ; i< arr.length ; i++){
            if(arr[i]==search){
                System.out.println("index: " + i);
                break;
            }
        }
        for(int i : list){
            if(i==search){
                System.out.println("index :" + i);
                break;
            }
        }
        System.out.println("index :" + list.indexOf(search));
    }
}