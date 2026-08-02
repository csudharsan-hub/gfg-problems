class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum =0;
        int left = 0;
        int min = Integer.MAX_VALUE;
        for(int right = 0;right < nums.length;right++){
            sum += nums[right];
            if(sum == target){
                  min = Math.min(min,right - left +1);
            }else if(sum >= target){
                while(sum >= target){
                    min = Math.min(min , right - left + 1);
                    sum -= nums[left];
                    left++;
                }
            }
        }
        if(min != Integer.MAX_VALUE){
             return min;
        }
        return 0;
    }
}