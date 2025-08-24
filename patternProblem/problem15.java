public class problem15 {
    public static void main(String args[]){
         int n=15;
        for(int i=1;i<=n;i++){
            if(i%4==0||i%4==2){
                 System.out.print(" ");
                }
            if(i%4==3){
                 System.out.print("  ");
                }
            System.out.println("*");  
        }
            
     }
} 

    

