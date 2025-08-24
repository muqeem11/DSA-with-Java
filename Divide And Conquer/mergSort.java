public class mergSort {
    public static void mergSrt(int arry[],int si,int ei){

        if(si>=ei){
            return;
        }
        
        int mid=(si+ei)/2;
        mergSrt(arry, si, mid);//left
        mergSrt(arry, mid+1, ei);//right
        merg(arry,si,mid, ei);// for merg

    }


    public static void merg(int arry[],int si, int mid, int ei){
       int tem[]=new int[ei-si+1]; 
        int i=si;  
        int j= mid+1;
        int k=0;
       
        while(i<=mid && j<=ei){
            if(arry[i] < arry[j]){
                tem[k]=arry[i];
                i++;
              
            }
            else{
                tem[k]=arry[j];
                j++;

            }
            k++;
           

        }
         //left part

        while( i<=mid ){
                 tem[k++]=arry[i++];
            }
        //right part
        while( j<=ei ){
            tem[k++]=arry[j++];

        }   
        // copy in  orignal array
        for(k=0,i=si;k<tem.length;k++ ,i++){
            arry[i]=tem[k];
        } 
    }
    public static void print(int arry[]){
        for(int i=0;i<=arry.length-1;i++){
            System.out.print(arry[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arry[]={3,5,8,6,9,4,9};
        
       mergSrt(arry,0 , arry.length-1);
       print(arry);



    }    
}
//  slove this code  after kuch time
