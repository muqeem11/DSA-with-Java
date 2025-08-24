import java.util.*;
// STACK USING TWO QUEUE PUSH(o(n)) and pop(o(n))
// add (o(1))
public class p22 {
    static class stack{
      static Queue<Integer> q1=new LinkedList<>();
      static Queue<Integer> q2=new LinkedList<>();
      // is empty
      public static boolean isEmpty(){
        return q1.isEmpty() & q2.isEmpty();
      } 
      public static void push(int data){
        if(!q1.isEmpty()){
            q1.add(data);
        }
        if(!q2.isEmpty()){
            q2.add(data);
        }
      }
      // pop function 
      public static int pop(){

        if(isEmpty()){
            System.out.println(" stack is empty");
            return -1;

        }// stack 1
         int top =-1;
        if(!isEmpty()){
            while(!isEmpty()){
                top=q1.remove();
                if(isEmpty()){
                    break;
                }
                q2.add(top);

            }

        }
        else{
            while(!isEmpty()){
                top=q2.remove();
                if(isEmpty()){
                    break;
                }
                q1.add(top);

            }

        }
        return top;
      }
      public static int peek(){
        if(isEmpty()){
            System.out.println(" stack is empty");
            return -1;

        }// stack 1
         int top =-1;
        if(!isEmpty()){
            while(!isEmpty()){
                top=q1.remove();
                q2.add(top);

            }

        }
        else{
            while(!isEmpty()){
                top=q2.remove();
                q1.add(top);

            }

        }
        return top;

      }
    }
     public static void main(String args[]){
        Stack s= new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
        
    }
    
}
