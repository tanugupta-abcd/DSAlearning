package Lecture9;

import java.util.Arrays;

public class searchInStrings {
    public static void main(String[] args) {

        String str = "tanugupta";
        char ch = 'p';
        System.out.println(search(str,ch));
        System.out.println(Arrays.toString(str.toCharArray()));
        // string -->to char array -->then print char array by Arrays.toString
    }
    static  boolean search(String str , char target){
        if(str.length()<0){
            return false;
        }
        for(int i=0;i<str.length();i++){
            if(target== str.charAt(i)){
                return true;
            }
        }
        return false;
    }
    static  boolean search2(String str , char target){
        if(str.length()<0){
            return false;
        }
        for(char ch: str.toCharArray()){
            if( target == ch){
                return true;
            }
        }
        return false;
    }


}
