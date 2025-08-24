
public class linkedlist{
    public static class Node {
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public  static  Node head;
    public static Node tail;
    public static int sze;
////// add element at first
    public void addfirst(int data){
        // create ne node ;
        Node newNode= new Node(data);
        sze++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        // link newNode = head;
        newNode.next=head ;
        head=newNode;



    }  
    // add element at last of ll
    public void addlast(int data){
        // create a newNode 
        Node newNode =new Node(data);
        sze++;
        if(head==null){
            head=tail=newNode;
            return;

        }
        // update tail.next=newNode;
        tail.next=newNode;
        tail=newNode;


    }
    // print ll 
    public void print(){
        if(head==null){
            System.out.println("ll is empty");
            return;

        }
        Node temp=head;
        while(temp!=null){
            System.out.print(" " +temp.data);
            temp=temp.next;

        }
        System.out.println();
        
    }
    // add element at any position
    public  void add(int idx ,int data){
        if(head==null){
            addfirst(data);
            return;

        }
        Node newNode=new Node(data);
        sze++;
        int i=0;
        Node temp=head ;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;
       


    }
    // remove element form first
    public int  removefirst(){

        if(sze==0){
            System.out.println(" linklist is empty");
            sze=0;
            return Integer.MIN_VALUE;
        
        }else if(sze ==1){
            int val= head.data;
            head =tail=null;
            return val;

        }
        int val=head.data;
        head=head.next;
        sze--;

        return val;

    }
    // remove element from last
    public  int removelast(){
        if(sze==0){
            System.out.println(" ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(sze==1){
            int val=head.data;
            head=tail=null;
            sze=0;
            return val;

        }
        Node temp=head;
        for(int i=0;i<sze-2;i++){
            temp=temp.next;
        }
        int val =temp.next.data;
        temp.next=null;
        tail=temp;
        sze--;
        return val;

    }
    ///  problem 01-----search  for a keyin ll.return positive if it is found . 
    //and return negative if not found  
     public int itrsearch(int key){
        int i=0;
        Node temp=head;
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;

        }
        return -1;
     }
     ///  problem 02-----search  for a keyin ll.return positive if it is found . 
    //and return negative if not found  . using recursion
    // heper function
    public int helper(Node head, int key){
        if(head == null){
            return -1;
        }
        if (head.data == key){
            return 0;
        }
        int idx=helper(head.next, key);
        if(idx==-1){
            return -1;
        }
        return idx+1;

    }
    public int recSearch(int key){
        return helper(head, key);

    }
    // problem 03. reverse a ll using loop iterative approach 
    public void  reversell(){
        Node prev =null;
        Node cur =tail=head;
        Node next;
        while (cur!=null){
         next=cur.next;
         cur.next=prev;
         prev=cur;
         cur=next;   

        }
        head=prev;

    }
    // find and remove nth node from linkedkist 
    public void remove(int n){
        int sz=0;
        Node temp=head;
        while(temp != null){
            temp=temp.next;
            sz++;
        }
        if(sz==n){
            head=head.next;
            return;
        }
        // sz-n
        int i=1;
        int iTOfind=sz-n;
        Node prev=head;
        while(i<iTOfind){
            prev=prev.next;

            i++;
        }
        prev.next=prev.next.next;
    }
         // find mid of linked list
    public Node  findMid(Node head ){ 
        Node slow = head ;
        Node fast = head ;
        while( fast != null && fast.next !=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;

    } 
    // cheak given  linklist is plaidrome yes (return true ) or not return ( false )  
    public boolean cheakplaidrome(){
        if(head== null&& head.next==null){
            return true;
        }
        // step 01 find mid of lll
        Node mid=findMid(head);

        // step -2  reverse 2nd half
         Node prev=null;
         Node cur=mid;
         Node next;
         while(cur!=null){
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;

         }
         Node right=prev;// right haalf head;

         Node left =head;

        // step -3 cheak right half &left half 
        while(right!=null){
            if(right.data != left.data){
                return false ;

            }
            right=right.next;
            left = left.next;

        } 
        return true ;


    }
    // cheak given linked list is cyclic or not
    public  static boolean iscycle(){
        Node slow= head;
        Node fast=head;
        while(fast!= null && fast.next!=null ){
            slow= slow.next;
            fast=fast.next.next;
            if(fast==slow){
                ///  cycle  exites 
                return  true;
            }
        }
        // cycle dose not  exites
        return false;
    }
    public static void main (String args[]){
      
        

        // linkedlist ll= new linkedlist();
        // ll.addlast(1);
        // ll.addlast(2);
        // ll.addlast(3);
        // ll.addlast(2);
        // ll.addlast(1);
        // ll.print();
    
        
    //    System.out.println(linkedlist.sze);
           
    //    ll.print();
    //     ll.removelast();
    //    System.out.println(linkedlist.sze);
    //    ll.removelast();    
    //    ll.print();
    //    System.out.println(linkedlist.sze);
    //    //System.out.println(ll.itrsearch(3));
    //    System.out.println(ll.recSearch(2));
    //    ll.reversell();
    //    ll.print();
    //    System.out.println(ll.cheakplaidrome());

    head=new Node(1);
    head.next=new Node(2);
    head.next.next=new Node(3);
    head.next.next.next=head;
     

    System.out.println(iscycle());
    }
    
}
