public class PrntSubarray {
    public static void subArray(int number[]){
        int total=0;
        for(int i=0;i<number.length;i++){
            int start=i;
            for(int j=i;j<number.length;j++){
                int end=j;
                for(int k=start;k<=end;k++){
                    System.out.print(number[k]+",");
                   
                }
                 total++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println(total);
    }
    public static void main(String args[]){
        int number[]={1,2,3,4,5,6,7,8,9};
        subArray(number);

    }
    
}
