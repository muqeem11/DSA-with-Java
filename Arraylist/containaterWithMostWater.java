import java.util.ArrayList;

public class containaterWithMostWater{
    
    //  brout force approach TC O(n^2)
    // public static  Integer storeWater(ArrayList<Integer> ht){
    //     int maxWater=0;
    //   size();j++){
    //          int height =Math.min(ht.get(i), ht.get(j));
    //          int width=j-i;
    //          int contWatter=height*width;
    //          maxWater=Math.max(maxWater, contWatter);


    //         }
    //       }
    //       return maxWater;

    // }
    // 2 pointer approach  TC O(n)
    public static  Integer storeWater( ArrayList<Integer>  ht ){
        int maxWater=0;
        int lp=0;
        int rp=ht.size()-1;
        while(lp<rp){
            // calculate Trapwater
            int height=Math.min(ht.get(lp), ht.get(rp));
            int width=rp-lp;
             int containWater= height*width;
             maxWater=Math.max(maxWater, containWater);


            // update
            if(ht.get(lp)<ht.get(rp)){
                lp++;
            }
            else{
                rp--;
            }
        }
        return maxWater;
    }


    public static void main(String[] args){
        //height
    ArrayList<Integer> ht = new ArrayList<>();
      ht.add(1);
      ht.add(8);
      ht.add(6);
      ht.add(2);
      ht.add(5);
      ht.add(4);
      ht.add(8);
      ht.add(3);
      ht.add(7);
      System.out.println();
      System.out.println(" The Max water contain = " + storeWater(ht));
      
      
     
    }
    
}
