
import java.util.ArrayList;

public class maxNum {
    public static void main(String args[]){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(9);
        list.add(4);
        list.add(5);
        int min=Integer.MIN_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++){
         
            if(list.get(i)>min){
                min=list.get(i);
            }
             max =Math.max(min,list.get(i));
        }

      
        System.out.println("max value  " +min);
        System.out.println(max);

    }
    
}
