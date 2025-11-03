package Problems;

public class findNumbersWithEvenDigit1295 {
    public static void main(String[] args) {
        int[] nums ={12,345,2,6,7896,0,256,254,6359};
        System.out.println(findNumbersWithEvenDigit(nums));
    }

    static int numberOfDigits(int n){
        if(n<0){
            n=n*-1;
        }
        if(n==0){
            return 1;
        }
        int len =0;
        while(n!=0){
            n=n/10;
            len++;
        }
        return len;
    }

    static int numberOfDigits2(int n){
        if(n<0)
            n=n*-1;
        if(n==0)
            return 1;

        return (int)Math.log10(n)+1;
    }

    static int findNumbersWithEvenDigit(int[] nums){

        int count=0;
        for(int i:nums){
            if(numberOfDigits(i)%2==0){
                count++;
            }
        }
        return  count;
    }
}
