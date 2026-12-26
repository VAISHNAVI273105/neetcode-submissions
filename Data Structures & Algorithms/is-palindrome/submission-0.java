class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            
            if(Character.isLetterOrDigit(Character.toLowerCase(ch))){
                sb.append(Character.toLowerCase(ch));
            }
        }
        String s1=sb.toString();
        char[] v=s1.toCharArray();
        int left=0;
        int right=s1.length()-1;
        while(left<right){
            if(v[left]!=v[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
