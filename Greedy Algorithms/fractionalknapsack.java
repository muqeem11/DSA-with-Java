import java.util.*;


public class fractionalknapsack {
    public static void main(String args[]){
        int value[]={60,100,120};
        int weight[]={10,20,30};
        int wt=50;
        int finalval=0;

        double ratio[][]=new double[value.length][2];
        for(int i=0;i<value.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=value[i]/(double)weight[i];

        }
        //ascending order sorting 
        Arrays.sort(ratio, Comparator.comparingDouble(o ->o[1]));

        for(int i=ratio.length-1;i>=0;i--){
            int idx =(int) ratio[i][0];

            if(wt>=weight[idx]){
                // include full items 
                wt=wt-weight[idx];
                finalval=finalval+value[idx];


            }else{
                //include fractional items
                finalval+=(ratio[i][1]*wt);
                wt=0;
                break;

            }
        }
        System.out.println("final valur :  "+finalval); 



    }
    
}
