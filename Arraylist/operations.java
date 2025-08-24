import java.util.ArrayList;
public class operations {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        // add element
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        // get elements
        
        // System.out.println(list.get(0));
        // System.out.println(list.get(1));
        
        // // Remove element
        // list.remove(0);
        // System.out.println(list.get(0));
        list.set(2, 10);
        System.out.println(list);
        System.out.println(list.contains(5));
        System.out.println(list.contains(3));

        // size of arraylist with the help of size();
        System.out.print(list.size());
        for(int i=0;i<list.size();i++)
            System.out.println(list.get(i));
        }


        







        
    }
    

