

import java.util.ArrayList;

public class printroottoleafpath{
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
   public static void println(ArrayList<Integer> path){
    for( int i=0; i<path.size();i++){
        System.out.print(path.get(i)+" ");
    }
    System.out.println("NULL");

   }
   public static void printtoleaf(Node root, ArrayList<Integer> path){
    if(root==null){
        return ;
    }
    path.add(root.data);
    if(root.left==null&& root.right==null){
        println(path);
    }
    printtoleaf(root.left, path);
    printtoleaf(root.right, path);
    path.remove(path.size()-1);
   }

   public static void main(String args[]){
    int Value[]={5,1,3,4,2,7};
    Node root=null;
    for(int i=0;i<Value.length;i++){
       root=(insert(root, Value[i]));
       
    }
    inorder(root);
    System.out.println();
   
    printtoleaf(root, new ArrayList<>());
    
}
}

