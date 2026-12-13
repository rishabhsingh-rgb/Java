class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            if(i%2==0){
                ans.append(s.charAt(i));
            }
            else{
                int num=s.charAt(i)-'0';
                char ch=(char)('a'+(s.charAt(i-1)-'a'+num)%26);
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}
