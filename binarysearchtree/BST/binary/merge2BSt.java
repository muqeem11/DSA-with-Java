
import java.util.ArrayList;

public class merge2BSt {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=this.right=null;
        }
    }
    public static void getinorder(Node root,ArrayList<Integer> arr){
        if(root==null){
            return;
        }
        getinorder(root.left,arr);
        arr.add(root.data);
        getinorder(root.right,arr);
    }
    public static Node createBST(ArrayList<Integer> arr, int st, int end){
        if(st>end){
            return null;
        }
        int mid =(st+end)/2;
        Node root=new Node(arr.get(mid));
        root.left=createBST(arr, st, mid-1);
        root.right=createBST(arr, mid+1, end);
        return root;

    }
    public static Node mergeBSTs(Node root1, Node root2){
        // step 1;
        ArrayList<Integer> arr1=new ArrayList<>();
        getinorder(root1, arr1);
        // step 2;
        ArrayList<Integer> arr2=new ArrayList<>();
        getinorder(root2, arr2);
        //merge
        int i=0; int j=0;
        ArrayList<Integer> finalarr=new ArrayList<>();
        while(i<arr1.size()&&j<arr2.size()){
            if(arr1.get(i)<=arr2.get(j)){
                finalarr.add(arr1.get(i));
                i++;
            }else{
                finalarr.add(arr2.get(j));
                j++;
            }

        }
        while(i<arr1.size()){
            finalarr.add(arr1.get(i));
            i++;
        }
        while(j<arr2.size()){
            finalarr.add(arr2.get(j));
            j++;
        }
        // sorted  AL -> balanced BST
         Node root= createBST(finalarr, 0, finalarr.size()-1);
         return root;


    }
    public static void preorder(Node root){
        if(root==null){
            return;

        }
        System.out.print(root.data+ " ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String args[]){
        /*
         *           2
         *          / \
         *         1   4
         *     BST 1 
         */
         Node root1= new Node(2);
         root1.left=new Node (1);
         root1.right=new Node (4);  
         /*
          *         9
                   / \
                  3  12
                  BST 2 
          */
          Node root2=new Node(9);
          root2.left=new Node(3);
          root2.right=new Node (12);
         /*
          *                3
                        /     \
                       1       9
                        \     / \
                          2  4   12
                          final merge BST

          */
         Node root=mergeBSTs(root1, root2);
         preorder(root);


        
    }
    
}
