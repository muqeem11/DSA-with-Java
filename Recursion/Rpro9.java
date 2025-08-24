public class Rpro9 {
    // calculate power of x power n
    public static int pow(int x,int n){
        if(n==1){
            return x;
        }
        return x* pow(x, n-1);
    
    }
    public static void main(String args[]){
       int n=10;
       int x=2;
       System.out.println(pow(x, n));
    }
    
}
