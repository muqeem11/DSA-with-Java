import java.util.ArrayList;

public class multidim {
    public static void main(String args[]){
        ArrayList<ArrayList<Integer>> mainlst=new ArrayList<>();
        ArrayList<Integer> list1= new ArrayList<>();
        ArrayList<Integer> list2= new ArrayList<>();

        ArrayList<Integer> list3= new ArrayList<>();

        ArrayList<Integer> list4= new ArrayList<>();
        for(int i=0;i<=5;i++){
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
            list4.add(i*4);
        }
        mainlst.add(list1);
        mainlst.add(list2);
        mainlst.add(list3);
        mainlst.add(list4);
        System.out.println(mainlst);
        System.out.println();
        for(int i=0;i<mainlst.size();i++){
            ArrayList<Integer> curr=mainlst.get(i);
            for(int j=1;j<curr.size();j++){
               System.out.println( curr.get(j));
            }
System.out.println();

        }



System.out.println();
    }
    
}
