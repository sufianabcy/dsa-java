import java.util.*;

class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] prefix=new int[nums.length+1];

        for(int i=0;i<nums.length;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            int diff=prefix[i+1]-k;
            count+=map.getOrDefault(diff,0);
            map.put(prefix[i+1],map.getOrDefault(prefix[i+1],0)+1);
            
        }
        return count;
    }
}
