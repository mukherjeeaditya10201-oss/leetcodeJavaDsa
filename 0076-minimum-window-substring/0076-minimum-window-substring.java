class Solution {
    public String minWindow(String s, String t) {
        int minLen=Integer.MAX_VALUE;int start=0;
       // String ans="";
        int n=s.length();

        // for(int i=0;i<n;i++){
        //     int freq[]=new int[128];
        //     for(char c:t.toCharArray()){
        //         freq[c]++;
        //     }
        //     for(int j=i;j<n;j++){
        //         boolean valid=true;
        //         freq[s.charAt(j)]--;
        //         for(char c:t.toCharArray()){
        //             if(freq[c]>0){
        //                 valid=false;
        //                 break;
        //             }

        //         }
        //         if(valid&& j-i+1<minLen){
        //             minLen=j-i+1;
        //             ans=s.substring(i,j+1);
        //         }
        //     }
        // }
        // // return ans;

        int left=0;
        int freq[]=new int[128];
        for(char c:t.toCharArray()){
            freq[c]++;       
        }
        int count=t.length();
        for(int right=0;right<n;right++){
            char c=s.charAt(right);
            if(freq[c]>0){
                count--;

            }
            freq[c]--;
            while(count==0){
                if(right-left+1<minLen){
                    minLen=right-left+1;
                    start=left;
                }
                char ch=s.charAt(left);freq[ch]++;
                if(freq[ch]>0){
                    count++;
                }
                left++;

            }
        }
        return minLen==Integer.MAX_VALUE?"":s.substring(start,start+minLen);


    }
}