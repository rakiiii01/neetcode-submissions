class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            Character lchar=Character.toLowerCase(s.charAt(left));
            Character rchar=Character.toLowerCase(s.charAt(right));
             if (lchar!=rchar){
            return false;


        }
        left ++;
        right --;

       
        }
        return true;
        
    }
}
