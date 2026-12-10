class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int ans=0;
        int n=nums.size();
        for(int i=0;i<n;i++){
            int count=0;
            int num=i;
            while(num>0){
                if((num&1)==1){
                    count++;
                }
                num=num>>1;
            }
            if(count==k){
                ans+=nums.get(i);
            }
        }
        return ans;
    }
}
