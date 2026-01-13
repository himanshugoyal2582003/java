import java.util.*;

class Trans {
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
        System.out.println("Our's array:");
        for(int i=0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        for(int i : arr){
            System.out.println("\n" + i);
        }
        for(int i=0; i< list.size(); i++){
            System.out.println("ArrayList element: " + list.get(i));
        }
    }
}