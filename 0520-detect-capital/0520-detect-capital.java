class Solution {
    public boolean detectCapitalUse(String word) {
        int count=0;
        char[] a=word.toCharArray();
        for(char c:a){
            if('Z'-c >=0){
                count++;
            }
        }
        if(count==0 || count==a.length || count==1 && 'Z'-a[0]>=0){
            return true;
        }
        return false;
    }
}