import java.util.*;
// push at the bottom of stack 
public class Q1 {
    public static void pushatbottom(Stack<Integer> s,int data){
        if(s.empty()){
            s.push(data);
            return; 
        }
        int top=s.pop();
        pushatbottom(s, data);
        s.push(top);

    }
    public static void main(String args[]){
        Stack<Integer> s=new Stack<>();
        
        s.push(0);
        s.push(1);
        s.push(2);
        s.push(3);
        pushatbottom(s,4);
        while(s.empty()!=true){
            System.out.println(s.peek());
            s.pop();
            

        }

        
        

        




    }
    
}
