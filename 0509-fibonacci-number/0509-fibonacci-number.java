class Solution {
    public int fib(int n) {
    int t=0;
    if(n==1){
        return n;
    }
    int a=0;
    int b=1;
    int s=1;
    while(s<n){
        t=a+b;
        a=b;
        b=t;
        s++;
    }
    return t;
    }
}