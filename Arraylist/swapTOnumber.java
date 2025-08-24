import java.util.ArrayList;
import java.util.Collections;

public class swapTOnumber{
    public static void swap(ArrayList<Integer> list,int Idx1,int Idx2){
        int temp=list.get(Idx1);
        list.set(Idx1, list.get(Idx2));
        list.set(Idx2, temp);
    }
    public static void main(String args[]){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        swap(list, 2, 5);
        System.out.println(list);
        // Sort in accending order 
        Collections.sort(list);
        System.out.println(list);
        // sort in descending order
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);
     
    }
}