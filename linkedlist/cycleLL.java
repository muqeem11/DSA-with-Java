public class cycleLL {
    public static class Node{
        int data ;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }

    }
    public static Node head;
    public static Node tail;
    public static int size;

    public static  void addll(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=tail=newnode;
            return;

        }
        newnode.next=head;
        head=newnode;
    }

    public void addfirst(int data){
        // create ne node ;
        Node newNode= new Node(data);
        
        if(head==null){
            head=tail=newNode;
            return;
        }
        // link newNode = head;
        newNode.next=head ;
        head=newNode;



    }  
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
    public static boolean iscyclic(){
        if(head== null){ 
            return true;

        }
        Node slow =head;
        Node fast =head;
        while(fast !=null && fast.next!= null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;


    }

    public static  void removecycle(){
        // detect cycle
        Node fast=head;
        Node slow = head;
        boolean cyclic=false;
        

        while(fast!=null &&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow){
                cyclic=true;
                break;

            }

        }
        if(cyclic==false){
            return;
        }
        //find meeting point
        slow =head;
        Node prev=null;
        while (slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
            
            }
        

        // remove meeting point prev.next=null;
        prev.next =null;



    }
    public static  Node getMid(Node head){
        Node slow =head;
        Node fast=head.next;
        while(fast!=null&& fast.next!=null){
            slow =slow.next;
            fast=fast.next.next;

        }
        return slow;

    }
    public static Node merge(Node head1,Node head2){
        Node mergedll=new Node(-1);
        Node temp=mergedll;
        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;

            }
            else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;

            }
        }
        while(head1!=null){
            temp.next=head1;
            head1=head1.next;
                temp=temp.next;
        }
        while(head2!=null){
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergedll;
    }
    // merge sort in linked list
    public  static Node mergeSort(Node head2){
        if(head2==null || head2.next== null){
            return head2;

        }
        // find mid of linked list 
        Node mid =getMid(head2);

        // left and right ms
        Node righthalf=mid.next;
        mid.next=null;
        Node newleft=mergeSort(head2);
        Node newright=mergeSort(righthalf);

        // merge
        return merge(newleft, newright);

    }


    public static void main(String args[]){
        linkedlist ll= new linkedlist();
        ll.addlast(1);
        ll.addlast(2);
        ll.addlast(3);
        ll.addlast(2);
        ll.addlast(1);
        ll.print();
       // ll.head = ll.mergeSort(ll.head);

       


    //     head=new Node(1);
    // Node temp=new Node(2);
    // head.next=temp;
    // head.next.next=new Node(3);
    // head.next.next.next=temp;

    // System.out.println(iscyclic());
    // removecycle();
    // System.out.println(iscyclic());
  
    }
}