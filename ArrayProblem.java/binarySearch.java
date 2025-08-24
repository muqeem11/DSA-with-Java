public class binarySearch {
    public static int SearchNumber(int number[],int key){
        int start=0;
        int end=number.length-1;
        
        while(start<=end){
            int mid=(start+end)/2;
            if(number[mid]==key){
                return mid;
            }
            if(number[mid]>key){
                end=mid-1;
            }
            if(number[mid]<key){
                start=mid+1;
            }
        }
        return -1;
    }
      
    public static void main(String[] args) {
        int number[]={1,3,5,7,9,11,13,15,17,19};
        int key=17;
        System.out.println(SearchNumber(number, key) );  
        System.out.println((2+3)/2);    
    }
    
}
