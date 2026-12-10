class Solution {
    public boolean isSameAfterReversals(int num) {
        int a=num;
        int b=0;
        int c=0;
        while(num!=0){
            b=b*10+num%10;
            num/=10;
        }
        while(b!=0){
            c=c*10+b%10;
            b/=10;
        }
        return a==c;
    }
}