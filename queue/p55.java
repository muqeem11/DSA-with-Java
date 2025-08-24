import java.util.*;

public class p55 {
    //   queue using deque
    static class Queue{
        Deque<Integer> deque = new LinkedList<>();
        public void add(int data){
             deque.addLast(data);

        }
        public int remove(){
            return deque.removeFirst();
        }
         public int peek(){
             return  deque.getFirst();
         }


    }
    public static void main(String[] args) {
        Queue Q = new Queue();
        Q.add(1);
        Q.add(2);
        Q.add(3);
        Q.add(4);
        Q.add(5);
        System.out.println(" peek "+ Q.peek());
        System.out.println(Q.remove());
        System.out.println(Q.remove());
        System.out.println(Q.remove());
        System.out.println(Q.remove());
        System.out.println(Q.remove());
        



        
    }
    
}
