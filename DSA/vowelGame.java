class Solution {
    public boolean doesAliceWin(String s) {
        int count=0;
        for(char ch:s.toCharArray()){
            if("aeiou".indexOf(ch)!= -1){
                count++;
                break;
            }
        }
        if(count==1){
            return true;
        }
       
        return false;
    }
}
