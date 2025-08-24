
    public class Rpro10{
        // calculate power of x power n with less time
        public static int optamizpow(int x,int n){
            if(n==0){
                return 1;
            }
            int halfPower= optamizpow(x, n/2)*optamizpow(x, n/2);
            if(n%2!=0){
                halfPower=x*halfPower;
                return halfPower;
            }
            return halfPower;
            
        
        }
        public static void main(String args[]){
           int n=10;
           int x=2;
           System.out.println(optamizpow(x, n));
        }
        
    }
    

