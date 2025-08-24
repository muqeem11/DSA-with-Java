public class Rpro3 {
    public static int printFactorial(int n){
        if(n==0){
            
            return 1;

        }
        int fact=printFactorial(n-1);
         int fa=n*fact;
         return fa;
       
    }
    public static void main( String args[]){
        int n=5;
       System.out.println(printFactorial(n));
    }

    
}