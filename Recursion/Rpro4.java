public class Rpro4 {
    //sum of n natural number
    public static int calsum(int n) {
        if(n==1){
            return 1;
        }
        int sum=calsum(n-1);
        int suma=n+sum;
        return suma;

    }

   

    public static void main( String args[]){
        int n=5;
        int sum=calsum(n);
        System.out.println(sum);
        
           

    
}
}
