package Problems;

public class richestCustomerWealth1672 {
    public static void main(String[] args) {

        int[][] accounts = {{2,8,7},{7,1,3},{1,9,5}};
        System.out.println(richestCustomerWealth(accounts));
    }

    static int sumOfArray(int[] arr){
        int sum=0;
        for(int n:arr){
            sum+=n;
        }
        return  sum;
    }
    static int richestCustomerWealth(int[][] accounts){
        int wealth = sumOfArray(accounts[0]);
        for(int[] customer :accounts){
            int amount=sumOfArray(customer);
            if(amount>wealth){
                wealth=amount;
            }
        }
        return wealth;
    }
}
