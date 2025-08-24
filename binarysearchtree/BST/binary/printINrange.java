
public class printINrange {static    class Node {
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

public static void printINrang(Node root, int k1, int k2){
    if(root==null){
        return;
    }
    if(root.data>=k1&&root.data<=k2){
        printINrang(root.left, k1, k2);
        System.out.println(root.data);
        printINrang(root.right, k1, k2);

    }else if(root.data<k1){
        printINrang(root.left, k1, k2);
    }
    else{
        printINrang(root.right, k1, k2);
    }


}

public static void main(String args[]){
int Value[]={8,5,3,1,4,6,10,11,14};
Node root=null;
for(int i=0;i<Value.length;i++){
   root=(insert(root, Value[i]));
   
}
printINrang(root, 3, 11);
System.out.println();
inorder(root);
}
    
}
