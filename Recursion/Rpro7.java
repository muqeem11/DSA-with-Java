public class Rpro7 {
    public static int firstOccur(int arr[],int key,int i){
        if(key==arr[i]){
            return i;

        }
        if(i==arr.length-1){
            return -1;

        }
       return firstOccur(arr,key,i+1);
    }
    public static void main(String args[]){
        int arr[]={1,2,3,5,7,9,4,6,8};
        int a=firstOccur(arr, 8, 0);
        System.out.println(a);
    }
    
}
