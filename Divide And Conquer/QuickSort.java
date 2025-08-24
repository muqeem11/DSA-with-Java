public class QuickSort {
    public static void quicksort(int arry[],int si, int ei){
         ///base case  
        if(si>=ei){
            return;
        }
        // let pivot as the last element.....
        int pIdx=prtition( arry,si,ei);
        // return pivot index
        quicksort(arry,si,pIdx-1);
        // quicksort for lest part
        quicksort(arry,pIdx+1,ei);
        // quicksort for right part
        
       
    }
    
    public static int prtition(int arry[],int si,int ei){
        //// let pivot element is ei
        int pivot=arry[ei];
        // make space
        int i=si-1;
        for(int j=si;j<ei;j++){
            if(arry[j]<=pivot){
                i++;
                //swap element
                int temp=arry[j];
                arry[j]=arry[i];
                arry[i]=temp;


            }


        }
        // putdown piovt element at right index
        i++;
         //swap element
         int temp=pivot;
         arry[ei]=arry[i];
         arry[i]=temp;
         return i;
        }

    public static void  printArray(int arry[]){
        for(int i=0;i<=arry.length-1;i++){
            System.out.print(arry[i]+ " ");
        }
    }
    public static void main(String args[]){
        int arry[]={3,5,8,6,9,4,9,-5};
        quicksort(arry, 0,arry.length-1);
        printArray(arry);
    }
    
}
