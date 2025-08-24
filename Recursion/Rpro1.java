public class Rpro1 {
    //print number from n to 1 ( in decrasing order)
    public static void printrecursion(int n){
        if(n==1){
            System.out.println(1);
            return;
            
        }
        System.out.print(n+" ");
        printrecursion(n-1);
    }
    public static void main(String args[]){
        int n=10;
        printrecursion(n);

    }


    
}
