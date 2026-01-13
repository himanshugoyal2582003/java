import java.util.*;

class Delete {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter index");
        int index = scanner.nextInt();


        int [] arr = new  int[index ];
        ArrayList<Integer> list = new ArrayList<>();


        for(int i=0; i<index; i++){
            arr[i] = scanner.nextInt();
            list.add(arr[i]);
        }
        
        
        System.out.println("Enter value to delete");
        int value = scanner.nextInt();
        int indexdelete = 0;
        for(int i =0 ; i< arr.length ; i++){
            if(arr[i]==value){
                indexdelete = i;
                break;
            }
        }

        for(int i=indexdelete ; i< arr.length ; i++){
            if(i== arr.length -1){
                arr[i]=0;
                break;
            }
            arr[i]= arr[i+1];
        }

        list.remove(indexdelete);




       if(arr.length>0){
         for(int i : arr){
            System.out.println("\n" + i);
        }
        for(int i=0; i< list.size(); i++){
            System.out.println("ArrayList element: " + list.get(i));
        }
       }



    }
}