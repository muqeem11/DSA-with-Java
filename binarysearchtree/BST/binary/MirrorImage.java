
public class MirrorImage {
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
    public static Node insert(Node root, int val){
        if(root==null){
            root=new Node(val);
            return root;
        }
        //left subtree
        if(root.data>val){
            root.left=insert(root.left, val);
        }
        //rigth subtree
        if(root.data<val){
            root.right=insert(root.right, val);
        }
        return root;

    }

    public static void main(String[] args){
        int Value[]={8,5,3,1,4,6,10,11,14};
        Node root=null;
        for(int i=0;i<Value.length;i++){
             root=insert(root, Value[i]);

        }
        
        inorder(root);
        System.out.println();
        creatMirror(root);
        inorder(root);


    }
    public static Node creatMirror(Node root){
        if(root==null){
            return null;
        }
        Node lefts=creatMirror(root.left);
        Node rights=creatMirror(root.right);
        root.left=rights;
        root.right=lefts;
        return root;

        

    }
    public static void inorder(Node root){
        if(root==null){
            return ;

        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    
}
