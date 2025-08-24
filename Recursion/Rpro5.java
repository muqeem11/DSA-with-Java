public class Rpro5 {
    // calculate fibonacci
    public static int fibonacciNumber(int n){
        if(n==0){
            return 0;

        }
        if(n==1){
            return 1;

        }
        int fibnm1=fibonacciNumber(n-1);
        int fibnm2=fibonacciNumber(n-2);
        int fibn=fibnm1+fibnm2;
        return fibn;
    }
    public static void main(String args[]){
        int n=4;
        System.out.println(fibonacciNumber(n));
    }
    
}
