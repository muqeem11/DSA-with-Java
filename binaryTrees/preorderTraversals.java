package binaryTrees;

public class preorderTraversals {
    static class Node{
        int data ;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }
    }
    static class  binaryTree{
        static int idx=-1;
        public  Node  buildTree(int node[]){
            idx++;
            if(node[idx]==-1){
                return null;

            }
            Node newNode=new Node(node[idx]);
            newNode.left=buildTree(node);
            newNode.right=buildTree(node);
             return newNode;
            

        }
         public  void preorder(Node root){
            if(root==null){
              System.out.print("-1" +" ");
              return;

            }
            System.out.print(root.data +" ");
            preorder( root.left);
            preorder(root.right);
         }

    }
    public static void main(String[] args){
        int node[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        binaryTree tree = new binaryTree();
        Node root=tree.buildTree(node);
        tree.preorder(root);


    }
}
