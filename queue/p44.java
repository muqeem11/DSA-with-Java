import java.util.*;
public class p44 {
    // stack using qeque
    static class Stack{
        Deque<Integer> s=new LinkedList<>();
       
       public void push(int data){
         s.addLast(data);
       }
       public int pop(){
        return s.removeLast();
       }
       public int peek(){
        return s.getLast();
       }
    }
  
    public static void main(String[] args) {
        Stack  s=new Stack();
        s.push(0);
        s.push(1);
        s.push(2);
        s.push(3);
       System.out.println(" peek= "+ s.peek());
       System.out.println(s.pop());
       System.out.println(s.pop());
       System.out.println(s.pop());
        
    }
    
}
