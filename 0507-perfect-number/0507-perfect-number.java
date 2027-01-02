class Solution {
    public boolean checkPerfectNumber(int num) {
    int original = num;
    if(num<=0)
    {
        return false;
    }
    int m = 0;
    for(int i=1;i<num;i++)
    {
        if(num%i == 0)
        {
            m = m+i;
        }
    }
    if(m == original)
    {
        return true;
    }    
    else
    {
        return false;
    }
    }
}