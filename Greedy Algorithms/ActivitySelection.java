import java.util.*;



public class ActivitySelection {
    public static void main(String args[]){
        int start[]={1,3,0,5,8,5};
        int end[]={9,2,4,6,7,9};
        //sortin base on end time
        int Activities[][]=new int[start.length][3];
        for(int i=0;i<start.length;i++){

            Activities[i][0]=i;
            Activities[i][1]=start[i];
            Activities[i][2]=end[i];
            
        } 
        // lambda funtion shortform
        Arrays.sort(Activities, Comparator.comparingDouble(o ->o[2]));
        int maxACt=0;
        ArrayList<Integer> ans=new ArrayList<>();
        maxACt=1;
        int lastend =Activities[0][1];
        ans.add(Activities[0][0]);
        for(int i=1;i<end.length;i++){
            if(Activities[i][1]>=lastend){
                maxACt++;
                lastend=Activities[i][2];
                ans.add(Activities[i][0]);
            }
        }
        System.out.println("max activity is = "+maxACt);
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");
        }

    }
   
}
