

public class IsvalidBST {
    static    class Node {
        int data ;
        Node left;
        Node right;
        Node (int data){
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
   public static void inorder(Node root){
       if(root==null){
           return;

       }
       inorder(root.left);
       System.out.print(root.data+" ");
       inorder(root.right);
   }
   public static boolean isValisdBst(Node root ,Node min, Node max){
    
    if(root==null){
        return true;
    }
    if(min!=null&& root.data<=min.data){
        return false;
    }
    if(max!=null&& root.data>=max.data){
        return false;
    }
    return isValisdBst(root.left, min, root)&&isValisdBst(root.right, root, max);
   }
  

   public static void main(String args[]){
    int Value[]={8,5,3,6,10,11,14};
    Node root=null;
    for(int i=0;i<Value.length;i++){
       root=(insert(root, Value[i]));
       
    }
    inorder(root);
    System.out.println();
    if(isValisdBst(root, null, null)){
        System.out.println("valid");
    }else{
        System.out.println("Not Valid ");
    }
    
}
}