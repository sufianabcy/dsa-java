import java.util.*;

// 560 again, re-solved from a blank file on 18 Dec: a running sum instead of the prefix array (O(1) extra besides the map)
class Solution {
    public int subarraySum(int[] nums, int k) {
        int sum =0;
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int difference = sum-k;
            count+=map.getOrDefault(difference ,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
