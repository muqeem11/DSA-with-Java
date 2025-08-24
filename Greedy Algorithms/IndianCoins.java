import java.util.*;


public class IndianCoins {

    /**
     * @param args
     */
    public static void main(String args[]){
        Integer coins[]={1,2,5,10,20,50,100,500,2000};
        Arrays.sort(coins, Comparator.reverseOrder());
        int countofcoins =0;
        int amount=121;
        ArrayList<Integer> ans =new ArrayList<>();

        for(int i=0;i<coins.length;i++){
            if(coins[i]<=amount){
                while(coins[i]<=amount){

                    countofcoins++;
                    ans.add(coins[i]);
                    amount-=coins[i];
                }
            }
        }
        System.out.println( "count of coins for this "+amount+" is : "+countofcoins);
        for(int i=0;i<ans.size();i++){
            System.out.print("coins is" +ans.get(i)+" ");
        }
    }
    
}
