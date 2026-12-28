class Solution {
    public int fib(int n) {
        if(n<=1)
        {
            return n;
        }
       int pre0=0;
       int pre1=1;
       for(int i=1;i<n;i++){
       int temp= pre0+pre1;
       pre0=pre1;
       pre1=temp;
       }
       return pre1;
    }
}