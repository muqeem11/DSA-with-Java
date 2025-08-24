
public class deleteNode {
    static class Node {
        int data; 
        Node left;
        Node right;
        public Node(int data){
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
    public static void inorder(Node root){
        if(root==null){
            return ;

        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static Node delete(Node root, int val){
        if(root.data>val){
            root.left=delete(root.left,val);
          
        }else if(root.data<val){
            root.right=delete(root.right, val);
        } 
        else{
            // case 1; 0 child  leaf Node delete
        if(root.left==null&& root.right==null){
            return null;
        }
        // case 2: 1 child 
        if(root.left==null){
        return root.right;

        }
        if(root.right==null){
          return root.left;
        }
        // case 3: Node have both child
        Node IS= findINorderSuccessror(root.right, val);
        root.data=IS.data;
        root.right=delete(root.right, IS.data);
    }
     return root;

    }
    public static Node findINorderSuccessror(Node root, int val){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }

    public static void main(String args[]){
        int Value[]={8,5,3,1,4,6,10,11,14};
        Node root=null;
        for(int i=0;i<Value.length;i++){
             root=insert(root, Value[i]);

        }
         root=delete(root, 14);
         System.out.println();
        inorder(root);
        

    }
    
}
