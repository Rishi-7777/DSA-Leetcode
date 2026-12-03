class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int num:nums){
        if(even(digits(num))){
            count++;
        }
    }
    return count;
    }
    public int digits(int num){
        int digit = 0;
        while(num>0){
            digit++;
            num = num/10;
        }
        return digit;
    }
    public boolean even(int num){
        if(num % 2 == 0){
            return true;
        }
        else{
            return false;
        }
    }
}