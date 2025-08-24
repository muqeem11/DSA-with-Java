public class maxsubarraysum1 {
    public static void subarraysum(int number[]){
        int maxsum=0;
        for(int i=0;i<number.length;i++){
            int start=i;
            for(int j=i;j<number.length;j++){
                int last=j;
                int curntsum=0;
                for(int k=start;k<=last;k++){
                 curntsum=curntsum+number[k];
                 if(maxsum<curntsum){
                    maxsum=curntsum;
                 }

                }
                System.out.println();

            }
            System.out.println();   
        } 
        System.out.println("MAX SUM=> "+ maxsum);
    }
    public static void main(String args[]){
        int number[]={1,-2,6,-1,3};
         subarraysum(number);      


    }
    
}
