public class trappingRainWater {
    public static void trapWater(int height[]){
        //calculate left boundary
        int n=height.length;
        int leftboundary[]= new int[n];
        leftboundary[0]=height[0];
        for(int i=1;i<n;i++){
            leftboundary[i]=Math.max(height[i], leftboundary[i-1]);
        }
         //calculate rigth boundary
         int rightboundary[]= new int[n];
         rightboundary[n-1]=height[n-1];
         for(int i=n-2;i>=0;i--){
             rightboundary[i]=Math.max(height[i], rightboundary[i+1]);
         }
         //CALCULATE TRAPPED WATER
         int  trappedwater=0;
         for(int i=0;i<n;i++){
            //calculate waterlevel
            int waterlevel=Math.min(rightboundary[i],leftboundary[i]);
            // calculate trapped water
            trappedwater+=waterlevel-height[i];
         }


       System.out.println(" TOTAL TRAPPED WATER =>  "+ trappedwater);
    }
    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};
        trapWater(height);

    }
    
}
