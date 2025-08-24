public class largestINarry {
    public static int getlargest(int number[] ){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<=number.length-1;i++){
            if(number[i]>largest){
                largest=number[i];
            }
            if(number[i]<smallest){
             smallest=number[i];
            }
        }
        System.out.println("smallest number is " + smallest);
         return largest;
    }
    public static void main(String args[]){
        int number[]={1,2,4,7,9,6,3};
        System.out.println( "largest number is "+getlargest(number));

    }
    
}
