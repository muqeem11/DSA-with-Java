package binaryTrees;

public class Mindistance2Node {
    static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }
    } 
    public static  int lcadist(Node root , int n){
        if(root==null){
            return -1;

        }
        if(root.data==n){
            return 0;

        }
        int leftdist=lcadist(root.left, n);
        int rightdist=lcadist(root.right, n);
        if(leftdist==-1 &&rightdist==-1){
            return -1;

        }
        if(leftdist==-1){
            return rightdist+1;

        }else{
            return leftdist+1;

        }
        

    

    }
    public static Node lca(Node root, int n1,int n2){
        if(root==null|| root.data==n1  || root.data==n2){
            return root;
        }
        Node leftlca=lca(root.left, n1, n2);
        Node rightlca=lca(root.right, n1, n2);
        if(leftlca==null){
            return rightlca;

        }
        if(rightlca==null){
            return leftlca;
        }
        return root;

    }
    public static int mindist( Node root, int n1, int n2){
       Node lca=lca(root, n1, n2);
       int dist1=lcadist(lca, n1);
       int dsit2=lcadist(lca, n2);
       return dist1+dsit2;

    }
    public static void main(String args[]){
        Node root =new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right= new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        int n1=6;
        int n2=5;
        System.out.println(lca(root, n1, n2).data);
        System.out.println(mindist(root, n1, n2));
        

    }
    
}
