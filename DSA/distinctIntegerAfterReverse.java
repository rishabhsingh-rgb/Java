class Solution {
    public int countDistinctIntegers(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
            int revNum=0;
            while(num>0){
                int rem=num%10;
                revNum=revNum*10+rem;
                num/=10;
            }
            set.add(revNum);
        }
        return set.size();
    }
}
