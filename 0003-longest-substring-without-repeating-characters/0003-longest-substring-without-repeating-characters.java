class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set <Character> str=new HashSet<>();
        int left=0;
        int right=0;
        int max=0;
        for(right=0;right<s.length();right++){
            if(!str.contains(s.charAt(right))){
                str.add(s.charAt(right));
            }
            else{
                while(str.contains(s.charAt(right))){
                    str.remove(s.charAt(left));
                    left++;
                }
                str.add(s.charAt(right));
                }
                max=Math.max(max,right-left+1);
            }
            return max;
        }
}