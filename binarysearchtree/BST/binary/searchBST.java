

public class searchBST {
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
        if(root.data>val){
            // left subtree
            root.left=insert(root.left,val);

        }if(root.data<val){
            // rigth subtree 

           root.right= insert(root.right,val);

        }
        return root;
    }
    public static boolean search(Node root,int k){
        if(root==null){
            return false;

        }
        if(root.data==k){
            return true;

        }
        if(k<root.data){
          return search(root.left, k);

        }
        if(k>root.data){
            return search(root.right, k);
        }
        return false;
    }
    public static void inorder(Node root){
        if(root==null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);

    }
    public static void main(String args[]){
        int Value[]={5,1,3,4,2,7};
        Node root=null;
     for(int i=0;i<Value.length;i++){
        root=(insert(root, Value[i]));
        
     }
     inorder(root);
     if(search(root, 7)){
        System.out.println("found ");
     }
     else{
        System.out.println("Not found");
     }

    }


}
