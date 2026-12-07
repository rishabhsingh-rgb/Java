class Solution {
    public int minimumCost(int[] nums) {
        int firstSmallest=51;
        int secondSmallest=51;
        if(nums.length==3){
            return nums[0]+nums[1]+nums[2];
        }
        for(int i=1;i<nums.length;i++){
            if(nums[i]<=firstSmallest){
                secondSmallest=firstSmallest;
                firstSmallest=nums[i];
            }
            else if(nums[i]>firstSmallest && nums[i]<secondSmallest){
                secondSmallest=nums[i];
            }
        }
        return nums[0]+firstSmallest+secondSmallest;
    }
}
