class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        // bruteforce
        // int count =0;
        // for(int i =0;i<(10^n);i++){
        //     while(i!=0){
        //         int a =i%10;
        //     }
        // extracting everything and checking if unique;
        // optimal: counting tital valids
         if (n == 0) return 1;
        if (n == 1) return 10;

        int count = 10;
        int current_digit_combinations = 9;
        int remainingChoices = 9;

        for (int i = 2; i <= n; i++) {

            current_digit_combinations = current_digit_combinations * remainingChoices;
            count = count + current_digit_combinations;
            remainingChoices--;
        }
        return count;
        
    }
}