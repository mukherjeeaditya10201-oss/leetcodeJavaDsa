class Solution {
    public int totalFruit(int[] fruits) {
        int n=fruits.length;int maxlen=0;
        // for(int i=0;i<n;i++){
        //     HashSet<Integer> hs=new HashSet<>();
        //     for(int j=i;j<n;j++){
        //          hs.add(fruits[j]);
        //         if(hs.size()<=2){
        //            maxlen=Math.max(maxlen,j-i+1);
                
        //         }
        //         else{ break;}
        //     }
        // }
        HashMap<Integer,Integer> map=new HashMap<>();
        int l=0;
        int r=0;
        while(r<n){
            map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
            while(map.size()>2){
                map.put(fruits[l],map.get(fruits[l])-1);
                if(map.get(fruits[l])==0){
                    map.remove(fruits[l]);
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
            r++;
        }
        return maxlen;
    }
}