// User function Template for Java

class Solution {
    public int reverseDigits(int n) {
        // Code here
        int temp=0;
        int rev=0;
                while(n>0){
            temp=n%10;
            if(temp==0){
                rev=rev*10;
            }
            else{
            rev=rev*10+temp;
            }
            n=n/10;
        }
        return rev;
    }
}
