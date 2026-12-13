class Solution {
    public String toLowerCase(String s) {
        char[] a=s.toCharArray();
        for(int i=0;i<a.length;i++){
            int n=(int)a[i];
            if(n>64 && n<91){
                a[i]=(char)(n+32);
            }
        }
        return String.valueOf(a);
    }
}