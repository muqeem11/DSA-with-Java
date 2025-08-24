public class maxsubarraysum2 {
    public static void prefixSum(int number[]){
        int maxsum=Integer.MIN_VALUE;
        int prefix[]= new int[number.length];
        prefix[0]=number[0];
        for(int i=1;i<number.length;i++){
          prefix[i]=prefix[i-1]+number[i];
        }
        for(int i=0;i<number.length;i++){
            int start=i;
            int currentsum=0;
            for(int k=i;k<number.length;k++){
                int end=k;
                currentsum=start==0? prefix[end]:prefix[end]-prefix[start-1];
                if(maxsum<currentsum){
                    maxsum=currentsum;
                }
            }
        }System.out.println("maxsum is=>"+ maxsum);
        
    }
    public static void main(String args[]){
int number[]={1,-2,6,-1,3};
prefixSum(number);

    }
    
}
