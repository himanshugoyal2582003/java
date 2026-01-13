import java.util.*;

class Insert {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter index");
        int index = scanner.nextInt();


        int [] arr = new  int[index +1];
        ArrayList<Integer> list = new ArrayList<>();


        for(int i=0; i<index; i++){
            arr[i] = scanner.nextInt();
            list.add(arr[i]);
        }

        System.out.println("Enter element to insert");
        int insert= scanner.nextInt();
        System.out.println("Enter position to insert");
        int position= scanner.nextInt();

        for(int i= arr.length -1 ; i>position; i--){
            if(i==position +1){
                arr[position]= insert;
                break;
            }
            arr[i]= arr[i-1];
        }

        list.add(position, insert);


        for(int i : arr){
            System.out.println("\n" + i);
        }
        for(int i=0; i< list.size(); i++){
            System.out.println("ArrayList element: " + list.get(i));
        }



    }
}