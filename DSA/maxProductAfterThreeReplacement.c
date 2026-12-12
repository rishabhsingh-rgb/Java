class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long max=0;
        long secondMax=0;
        int n=nums.length;
        if(Math.abs(nums[0])>Math.abs(nums[n-1])){
            max=Math.abs(nums[0]);
            if(Math.abs(nums[1])>Math.abs(nums[n-1])){
                secondMax=Math.abs(nums[1]);
            }
            else{
                secondMax=Math.abs(nums[n-1]);
            }
        }
        else{
            max=Math.abs(nums[n-1]);
            if(Math.abs(nums[0])>Math.abs(nums[n-2])){
                secondMax=Math.abs(nums[0]);
            }
            else{
                secondMax=Math.abs(nums[n-2]);
            }
        }
        return max*secondMax*100000;
    }
}
