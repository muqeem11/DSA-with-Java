import java.util.*;
// NEXT GREATER ELEMENT 
public class Q5ImpQues {
    public static void main(String args[]){
        int array[]={6,8,0,1,3};
        int nextgreater[]=new int[array.length];
        Stack<Integer> s= new Stack<>();
        int n=array.length;

        for(int i=n-1;i>=0;i-- ){
            // WHILE 
            while(!s.empty() && array[s.peek()]<=array[i]){
                s.pop();
             }
             // 2.IF-ELSE
            if(s.empty()){
                nextgreater[i]=-1;

            }
            else{
                nextgreater[i]=array[s.peek()];

            }
            // PUSH ON STACK
            s.push(i);

        }
        for(int i=0;i<n;i++){
            System.out.print(nextgreater[i]+" ");

        }


    }
    
}
