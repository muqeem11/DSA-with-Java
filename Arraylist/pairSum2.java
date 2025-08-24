import java.util.ArrayList;


public class pairSum2 {
    public static boolean pairSum1(ArrayList<Integer> list, int target){
        int bp=-1;
        for(int i=0;i<list.size();i++){
            if(list.get(i)>list.get(i+1)){
                bp=i;
                break;
            }


        }
        int lp=bp+1;
        int rp=bp;
        
        while(lp!=rp){
            if(list.get(rp)+list.get(lp)==target){
                return true;


            }
            if(list.get(rp)+list.get(lp)<target){
                lp=(lp+1)%list.size();
            }
            if(list.get(rp)+list.get(lp)>target){
                rp=(list.size()+rp-1)%list.size();
            }
        }
        return false;

    }
    public static void main(String[] args) {
        int target=16;
        ArrayList<Integer> list=new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        System.out.println(pairSum1(list, target));

    }
    
}
