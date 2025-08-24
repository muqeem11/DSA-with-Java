 

public class largestisBST {
    static class   Info{
        boolean Isbst;
        int size;
        int min;
         int max;
         public  Info(boolean Isbst, int size, int min, int max){
            this.Isbst=Isbst;
            this.size=size;
            this.min=min;
            this.max=max;
         }

    }
    public static int  maxBST=0;
    
    public static Info largestBSt( Node root){
        if(root== null){
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        Info leftIngo=largestBSt(root.left);
        Info rightINfo=largestBSt(root.right);
        int size=leftIngo.size+rightINfo.size+1;
        int min=Math.min(root.data, Math.min(leftIngo.min,rightINfo.min));
        int max=Math.max(root.data, Math.max(leftIngo.max, rightINfo.max));


        if(root.data<=leftIngo.max || root.data>=rightINfo.min){
            return new Info(false, size, max, min);
        }
        if(leftIngo.Isbst && rightINfo.Isbst){
            maxBST=Math.max(maxBST, size);
            return new Info(true, size, max, min);

        }
        return new Info(false, size, max, min);

    }

    public static class Node{
        int data;
         Node left;
         Node  right;
          public Node(int data){ this.data= data;
           this.right=this.left=null;
         }
     }
    
        
        

     
    public static void main(String args[]){
       Node root=new Node(50);
       root.left=new Node(30);
       root.left.left=new Node(5);
       root.left.right=new Node(20);
       root.right=new Node(60);;
       root.right.right=new Node(70);
       root.right.right.right=new Node(80);
       root.right.right.left=new Node(65);
       root.right.left=new Node(45);
        largestBSt(root);
        System.out.println("largest BST size " + maxBST);
    }
}
