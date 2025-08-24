public class sortedrotatedArray {
    public static int search(int array[],int target,int si,int ei){
        if(si>ei){
            return -1;

        }
        int mid=si+(ei-si)/2;
        if(target==array[mid]){
            return mid;

        }//target is  lie on line one 
        if(array[si]<array[mid]){
            if(array[si]<=target&& target<=array[mid]){
                return search(array, 0, si, mid-1);
            }
            else{
                return search(array, target, mid+1, ei);
            }

        }
        else{
            return 1;

        }
        ///target is lie on line 2

    //    // else{
    //         if(array[mid]<=target&&target<=array[ei]){
    //             return search(array, target, mid, ei);
    //         }
    //         else{
    //             return search(array, target, mid-1, si);
    //         }

    //     }
    }

    public static void main(String args[]){
        int array[]={4,5,6,7,0,1,2,3};
        int target=0;// output->4
        int index= search(array, target, 0, array.length-1);
        System.out.println(index);




    }
    
}
