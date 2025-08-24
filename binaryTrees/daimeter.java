package binaryTrees;

public class daimeter {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }
         }
         public static int height(Node root){
            if(root==null){
                return 0;
            }
            int lh=height(root.left);
            int rh=height(root.right);
            return lh+rh+1;
         }
          public static int daimerter(Node root) {
            if(root==null){
                return 0;
            }
             int ld=daimerter(root.left);
             int rd=daimerter(root.right);
             int lh=height(root.left);
             int rh=height(root.right);
              int selfdai= lh+rh+1;
             return Math.max(selfdai,Math.max(ld,rd));

          }
    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.left.left=new Node(4);
        root.left.right= new Node(5);
        root.right=new Node(3);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        System.out.println(daimerter(root));

    }
    
}
