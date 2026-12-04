class Solution {
    public boolean isPalindrome(int x) {
        
        boolean palindrome = false;
        int rev = 0;
        int original = x;
        int last;
        while (x > 0){
            last = x % 10;
            rev = (rev * 10) + last;
            x = x / 10;
        }
        if(original == rev){
            palindrome = true;
        }
        return palindrome;
    }
 }
