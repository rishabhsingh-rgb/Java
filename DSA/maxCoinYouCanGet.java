class Solution {
    public int maxCoins(int[] piles) {
        int n=piles.length;
        int bob=n/3;
        Arrays.sort(piles);
        int ans=0;
        for(int i=n-2;i>=bob;i-=2){
            ans+=piles[i];
        }
        return ans;
    }
}
