class Solution:
    def isPalindrome(self, x: int) -> bool:
        if x<0:
            return False 
        number=x
        rev=0
        while number>0:
            d=number%10 
            rev=rev*10+d 
            number=number//10
        if x==rev:
            return True 
        else:
            return False
       