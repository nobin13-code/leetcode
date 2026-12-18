class Solution {
    public int reverse(int x) {
        int a=0;
        int p=0;
        while(x!=0){
            a=a*10+x%10;
            if((a-x%10)/10!=p){
                a=0;
            }
            p=a;
            x/=10;
        }
        return a;
    }
}