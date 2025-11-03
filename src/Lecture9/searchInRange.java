package Lecture9;

public class searchInRange {
    public static void main(String[] args) {
        String str ="tabugupta";
        char target = 'u';
        System.out.println(search(str,target,2,6));
    }
    static boolean search(String str , char target, int start, int end){
        if(str.length()<0){
            return false;
        }
        for(int i=start;i<=end;i++){
            if(str.charAt(i)== target){
                return true;
            }
        }
        return false;
    }
}
