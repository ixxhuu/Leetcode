class Solution {
    public int minimumSwaps(int[] nums) {
       int left =0;
        int right = nums.length-1;
        int count =0;
        while(left<right){
            if(nums[left]!=0){
                left++;
            }else if(nums[right]==0){
                right--;
            }else{
                int temp = nums[right];
                nums[right]=nums[left];
                nums[left]=temp;

                count++;
            }
        }
        return count;
    }
}