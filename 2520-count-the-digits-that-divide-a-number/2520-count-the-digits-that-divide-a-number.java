import java.util.*;
class Solution {
    public int countDigits(int num) {
        int last_digit =0;
        int count =0;
        int i = num;
        if(num==0 && num==1) return 1;
        while(i!=0){
             last_digit = i%10;
             if( num % last_digit  ==0) count++;
             i = (int) (i/10);
        }
        return count;
    }
}