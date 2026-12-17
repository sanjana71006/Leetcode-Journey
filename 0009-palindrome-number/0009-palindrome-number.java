class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int number=x;
        int rev=0;
        while(number>0){
            int d=number%10;
            rev=rev*10+d;
            number=number/10;
        }
        return x==rev;
    }
}