import java.util.*;
public class stackbyJDK {
    public static void main(String args[]){
        Stack<Integer> s= new Stack<>();
        s.push(0);
        s.push(1);
        s.push(2);
        s.push(3);
        while(s.isEmpty()!=true){
            System.out.println(s.peek());
            s.pop();
        }
    } 
}
