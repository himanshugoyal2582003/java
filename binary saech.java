import java.util.*;

class bs {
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
        
    }
}