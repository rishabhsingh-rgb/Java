class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int i=0;
        for(String word:words){
            int m=word.length();
            if((i+m)==n && (word.equals(s.substring(i,i+m)))){
                return true;
            }
            else if((i+m)<n && (word.equals(s.substring(i,i+m)))){
                i+=m;
            }
            else{
                return false;
            }
        }
        return false;
    }
}
