public class sellStock {
    public static int maxprofit(int stock[]){
        int maxpro=0;
        int buyprice=Integer.MAX_VALUE;
        for(int i=0;i<stock.length;i++)
        {
            if(buyprice<stock[i]){
              int pro=stock[i]-buyprice;
              if(maxpro<pro){
                maxpro=pro;
              }
            }
            
            if(buyprice>stock[i]){
                buyprice=stock[i];

            
            }
        }
        return maxpro;
    
    }
public static void main(String[] args) {
    int stock[]={7,1,5,3,6,4};
    System.out.println(maxprofit(stock));

}    
    
}
