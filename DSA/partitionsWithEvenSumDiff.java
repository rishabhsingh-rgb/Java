class Solution {
    public int countPartitions(int[] nums) {
        int totalSum=0;
        for(int num:nums){
            totalSum+=num;
        }
        int count=0;
        int partSum=0;
        for(int i=0;i<nums.length-1;i++){
            partSum+=nums[i];
            if((totalSum-partSum*2)%2==0){
                count++;
            }
        }
        return count;
    }
}
