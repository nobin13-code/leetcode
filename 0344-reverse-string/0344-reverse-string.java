class Solution {
    public void reverseString(char[] s) {
        int n=0;
        char[] a=new char[s.length];
        for(int i=s.length-1;i>=0;i--){
            a[n]=s[i];
            n++;
        }
        for(int i=0;i<s.length;i++){
            s[i]=a[i];
        }
    }
}