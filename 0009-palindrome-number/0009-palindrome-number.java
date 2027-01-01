class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)
        {
            return false;
        }
        int original = x;
        int m;
        int reverse = 0;
        while(x!=0)
        {
            m = x%10;
            x /= 10;
            reverse = reverse*10+m;
        }
        if(original==reverse)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}