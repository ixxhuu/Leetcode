class Solution {
    public int missingNumber(int[] nums) {
        int aSum = 0;
        int n = nums.length;
        int eSum = n*(n+1)/2;
        for(int i=0;i<nums.length;i++){
            aSum+=nums[i];
        }
        return eSum-aSum;
    }
}