class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen=0;
        // for(int i=0;i<s.length();i++){
        //     HashSet<Character> set=new HashSet<>();
        //     for(int j=i;j<s.length();j++){
        //         if(set.contains(s.charAt(j))){
        //             break;
        //         }
        //         set.add(s.charAt(j));
        //         maxLen=Math.max(maxLen,j-i+1);
        //     }
        // }
        // return maxLen;
        int l=0;
        int r=0;
        HashSet<Character> set=new HashSet<>();
        while(r<s.length()){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
           
            maxLen=Math.max(maxLen,r-l+1);
             r++;
        }
        return maxLen;
    }
}