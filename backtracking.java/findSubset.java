public class findSubset {
    public static void findSubSet(String str,String ans,int i){
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("null");
            }
            else{
                System.out.println(ans);
            }
            return;
        }
        findSubSet(str, ans+str.charAt(i), i+1);//choise yes
        findSubSet(str, ans, i+1);// No



    }
    public static void main(String[] args) {
        String str="abc";
        findSubSet(str, "", 0);

    }
    
}
