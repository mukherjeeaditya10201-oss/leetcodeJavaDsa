class Solution {
    public int longestOnes(int[] nums, int k) {
        //brute
        int n=nums.length;
        int maxLen=0;
        // for(int i=0;i<n;i++){
        //     int zero=0;
        //     for(int j=i;j<n;j++){
        //         if(nums[j]==0){
        //             zero++;
        //         }
        //         if(zero<=k){
        //             maxLen=Math.max(maxLen,j-i+1);
        //         }
        //         else{
        //             break;
        //         }
        //     }

        // }
        // return maxLen;
        int l=0;int zeroes=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0){
                zeroes++;
            }
            while(zeroes>k){
                if(nums[l]==0){
                    zeroes--;
                }
                l++;
            }
            maxLen=Math.max(maxLen,r-l+1);
        }
        return maxLen;
    }
}