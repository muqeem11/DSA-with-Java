public class pairINarray {
    public static void pair(int number[]){
      int n=number.length-1;
      for(int i=0;i<=n;i++){
        for(int j=i+1;j<=n;j++){
          System.out.print("("+number[i]+","+number[j]+")");  
        }
        System.out.println();
      }

    }
 
    public static void main(String args[]){
        int number[]={1,2,3,4,5,6,7,8,9};
        pair(number);
    }
}
