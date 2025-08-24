import java.util.*;

public class NSActivitySelection {
    public static void main(String args[]){
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};

         int activitys[][]=new int[start.length][3];
        
         for(var i=0;i<start.length;i++){
            activitys[i][0]=i;
            activitys[i][1]=start[i];
            activitys[i][2]=end[i];
            

         }
         // lambda punction=> shortform
         Arrays.sort(activitys,Comparator.comparingDouble(o -> o[2]));


         int maxAc=0;

         ArrayList<Integer> ans= new  ArrayList<>();
         maxAc=1;
        
         ans.add(activitys[0][0]);
         int lastend=activitys[0][2];
         for(int i=1;i<end.length; i++){
            if(activitys[i][1]>=lastend){
                maxAc++;
                ans.add(activitys[i][0]);
                lastend=activitys[i][2];
            }
         }
         System.out.println(" total activity "+ maxAc);
         for( int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i) +" ");
         }
         System.out.println();
         




    }
    
}
