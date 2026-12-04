class Solution {
    public int differenceOfSum(int[] nums) {
        int eleSum = 0;
        int digitSum = 0;
        for(int num: nums){
            if(num > 9){
                digitSum += findDigitSum(num);
            }else{
                digitSum += num;
            }

            eleSum += num;
        }

        return Math.abs(eleSum - digitSum);
    }

    public int findDigitSum(int num){
        int sum = 0;
        while(num!=0){
            sum += num%10;
            num/=10;
        }

        return sum;
    }
}